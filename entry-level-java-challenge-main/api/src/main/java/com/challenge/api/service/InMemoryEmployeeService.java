package com.challenge.api.service;

import com.challenge.api.dto.CreateEmployeeActions;
import com.challenge.api.exceptions.*;
import com.challenge.api.model.Employee;
import com.challenge.api.model.impl.EmployeeEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/**
 * ------------------------------------------------------------------------
 * InMemoryEmployeeService
 * ------------------------------------------------------------------------
 * Thread-safe in memory service interface for handling EmployeeService
 * Operations:
 * - Email Uniqueness: Flag DuplicateEmployeeException if email is already registered
 * - Client provided UUID Verification:
 *      If provided:
 *      must be valid (InvalidEUuidException otherwise)
 *      must be unique (DuplicateEmployeeException otherwise)
 *      Else:
 *      random UUID will be generated and set
 * - Termination Date Verification: termination >= hire date (InvalidEmployeeDatesException otherwise)
 * - Normalize inputs for first, last, and full name along with email (all lowercase)
 * - consistency across UUID and email indices
 * All errors are runtime errors and controller will convert to HTTP errors with messages
 * Logging:
 *  - successful creation of Employee -> store UUID and email
 *  - duplicate attempts -> WARN
 *  - read operations -> DEBUG
 * ------------------------------------------------------------------------
 */

@Service public class InMemoryEmployeeService implements EmployeeService {

    // Logger
    private static final Logger log = LoggerFactory.getLogger(InMemoryEmployeeService.class);

    // UUID storage in concurrent hash map
    private final ConcurrentHashMap<UUID, EmployeeEntity> employeesByUuid = new ConcurrentHashMap <>();

    // email storage (all lowercase) storage in concurrent hash map
    private final ConcurrentHashMap<String, UUID> idByEmail = new ConcurrentHashMap <>();

    // security lock to ensure create is atomic
    private final ReentrantLock createLock = new ReentrantLock();

    // below are all public QUERIES

    // returns list of all employees without internal type leaks
    @Override
    public List<Employee> getAll() {
        // debugging logging of employee count
        int size = employeesByUuid.size();
        log.debug("Total employee count: (count={})", size);

        // immutable snapshot creation w/ upcast
        List<Employee> snapshot = new ArrayList<>(employeesByUuid.values());
        return Collections.unmodifiableList(snapshot); // ensures no internal type leaks
    }

    // returns single employee specified by UUID (or exception if not found / invalid UUID)
    @Override public Employee getByUuid(UUID uuid) throws EmployeeNotFoundException {
        // double check no NULL UUID (controller should take care of this but doesn't hurt to doublecheck)
        if (uuid == null) {
            throw new EmployeeNotFoundException("Employee id cannot be null");
        }

        EmployeeEntity found = employeesByUuid.get(uuid);
        if (found == null) { // no employee w/ specified UUID found
            throw new EmployeeNotFoundException(uuid);
        }
        return found;
    }

    // handle employee creation w/ specified fields
    @Override public Employee create(CreateEmployeeActions request)
        throws InvalidUuidException, DuplicateEmployeeException, InvalidEmployeeDatesException {

        // Controller should prevent this, but this is a double check
        if (request == null) {
            throw new IllegalArgumentException("Null request received");
        }

        // Client provided UUID check or creation if not provided
        UUID uuid = null;
        String strUuid = request.getUuid();
        if (strUuid != null && !strUuid.isBlank()) {
            try { // malformed or invalid provided UUID check
                uuid = UUID.fromString(strUuid.trim());
            } catch (IllegalArgumentException ex) {
                throw InvalidUuidException.malformed(strUuid);
            }
        }
        // UUID generation when not provided
        if (uuid == null) {
            uuid = UUID.randomUUID();
        }

        // Name and Email normalization
        String firstName = request.getFirstName().trim();
        String lastName = request.getLastName().trim();

        // Job title normalization
        String jobTitle = request.getJobTitle();
        if (jobTitle != null) {
            jobTitle = jobTitle.trim();
            if (jobTitle.isEmpty()) {
                jobTitle = null;
            }
        }

        // Age and salary
        Integer age = request.getAge();
        Integer salary = request.getSalary();

        // Keep original email for storage but use lowercase email for secondary id
        String email = request.getEmail().trim();
        String emailLower = email.toLowerCase(Locale.ROOT);

        Instant hireDate = request.getContractHireDate();
        Instant terminationDate = request.getContractTerminationDate();

        // Termination date validation if provided (termination >= hire)
        if (terminationDate != null && terminationDate.isBefore(hireDate)) {
            throw InvalidEmployeeDatesException.terminationBeforeHire(hireDate, terminationDate);
        }

        // Use first and last name to create Full name
        String fullName = (firstName + " " + lastName).trim();

        // Ensurance of atomic creation path
        createLock.lock();
        try {
            // unique email creation check
            if (idByEmail.containsKey(emailLower)) {
                log.warn("Duplicate email attempt: {}", email);
                throw DuplicateEmployeeException.emailExists(email);
            }

            // unique client-supplied UUID check (and created uuid double check)
            if (employeesByUuid.containsKey(uuid)) {
                log.warn("Duplicate UUID attempt: {}", uuid);
                throw DuplicateEmployeeException.uuidExists(uuid.toString());
            }

            // create employee entity and store in both indices
            EmployeeEntity entity =
                    new EmployeeEntity(uuid, firstName, lastName, fullName, email, jobTitle, salary, age, hireDate, terminationDate);
            employeesByUuid.put(uuid, entity);
            idByEmail.put(emailLower, uuid);

            log.info("Created employee {} <{}>", uuid, email);
            return entity;
        } finally {
            createLock.unlock();
        }
    }
}