package com.challenge.api.service;

import com.challenge.api.dto.CreateEmployeeActions;
import com.challenge.api.exceptions.*;
import com.challenge.api.model.Employee;
import java.util.List;
import java.util.UUID;

/**
 * ------------------------------------------------------------------------
 * EmployeeService
 * ------------------------------------------------------------------------
 * Service interface defining domain operations for Employee resources
 *
 * Error Case Handling:
 * - Email Uniqueness: Flag DuplicateEmployeeException if email is already registered
 * - Client provided UUID Verification:
 *      If provided:
 *      must be valid (InvalidEUuidException otherwise)
 *      must be unique (DuplicateEmployeeException otherwise)
 *      Else:
 *      random UUID will be generated and set
 * - Termination Date Verification: termination >= hire date (InvalidEmployeeDatesException otherwise)
 * All errors are runtime errors and controller will convert to HTTP errors with messages
 * ------------------------------------------------------------------------
 */

public interface EmployeeService {

    /**
     * Get all employees
     * @return a list of all employees
     */
    List<Employee> getAll();

    /**
     * Get single employee filtered by UUID
     *
     * @param uuid of desired employee
     * @return matching employee with UUID specified
     * @throws EmployeeNotFoundException if no employee has specified UUID
     */
    Employee getByUuid(UUID uuid) throws EmployeeNotFoundException;

    /**
     * Create new employee with specified data
     *
     * - validates UUID if provided (InvalidUuidException if incorrect/invalid format)
     * - creates and sets UUID if not provided
     * - ensures uniqueness of employee information:
     *      DuplicateEmployeeException if email or UUID is already registered to another employee
     * - normalizes first, last, and full name
     * - validates correct hiring and termination dates (termination >= hiring)
     *
     * @param request api creation payload
     * @return created employee
     * @throws InvalidUuidException if request.uuid is malformed
     * @throws InvalidEmployeeDatesException if termination date is present and violates date rule
     * @throws DuplicateEmployeeException if email (or UUID if provided) is already registered
     */

    Employee create (CreateEmployeeActions request)
        throws InvalidUuidException, DuplicateEmployeeException, InvalidEmployeeDatesException;
}