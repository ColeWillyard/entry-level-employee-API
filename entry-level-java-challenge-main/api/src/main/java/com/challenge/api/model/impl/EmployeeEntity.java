package com.challenge.api.model.impl;

import com.challenge.api.model.Employee;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * ------------------------------------------------------------------------
 * EmployeeEntitiy
 * ------------------------------------------------------------------------
 * Rigid employee domain interface
 *
 * All normalization of names, validation of uniqueness/dates, etc. will be done
 * in the service layer
 * ------------------------------------------------------------------------
 */

public class EmployeeEntity implements Employee {

    // indentifier
    private UUID uuid;

    // name fields
    private String firstName;
    private String lastName;
    private String fullName;

    // mics fields
    private String email;
    private String jobTitle;
    private Instant contractHireDate;
    private Instant contractTerminationDate;
    private Integer salary;
    private Integer age;

    // default constructor
    public EmployeeEntity(){}

    // main constructor required for service mapping
    public EmployeeEntity(
            UUID uuid,
            String firstName,
            String lastName,
            String fullName,
            String email,
            String jobTitle,
            Integer salary,
            Integer age,
            Instant contractHireDate,
            Instant contractTerminationDate) {
        this.uuid = uuid;
        this.firstName = firstName;
        this.lastName = lastName;
        this.fullName = fullName;
        this.email = email;
        this.salary = salary;
        this.jobTitle = jobTitle;
        this.age = age;
        this.contractHireDate = contractHireDate;
        this.contractTerminationDate = contractTerminationDate;
    }

    // Employee INTERFACE bellow

    @Override public UUID getUuid() {
        return uuid;
    }

    // This is set by the Service or Data layer (depending on if client provided one)
    // if one was not provided, service will generate a random one

    @Override public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    @Override public String getFirstName() {
        return firstName;
    }

    // again, normalization happens in service layer
    @Override public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @Override public String getLastName() {
        return lastName;
    }

    @Override public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override public String getFullName() {
        return fullName;
    }

    // service also handles fullname consistency
    @Override public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @Override public String getJobTitle() {
        return jobTitle;
    }

    @Override public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    @Override public Integer getAge() {
        return age;
    }

    @Override public void setAge(Integer age) {
        this.age = age;
    }

    @Override public Integer getSalary(){
        return salary;
    }

    @Override public void setSalary(Integer salary) {
        this.salary = salary;
    }

    @Override public String getEmail() {
        return email;
    }

    @Override public void setEmail(String email) {
        this.email = email;
    }

    @Override public Instant getContractHireDate() {
        return contractHireDate;
    }

    @Override public void setContractHireDate(Instant contractHireDate) {
        this.contractHireDate = contractHireDate;
    }

    // If employee hasn't been terminated, returns NULL
    @Override public Instant getContractTerminationDate() {
        return contractTerminationDate;
    }

    // Set to NULL if not terminated
    @Override public void setContractTerminationDate(Instant contractTerminationDate) {
        this.contractTerminationDate = contractTerminationDate;
    }

    // quality of life and debugging functions bellow

    @Override public String toString() {
        return "EmployeeEntity{" +
                "UUID = " + uuid +
                ", firstname = " + firstName +
                ", lastname = " + lastName +
                ", fullname = " + fullName +
                ", age = " + age +
                ", jobTitle = " + jobTitle +
                ", salary = " + salary +
                ", email = " + email +
                ", contractHireDate = " + contractHireDate +
                ", contractTerminationDate = "+ contractTerminationDate +
                "}";
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EmployeeEntity that)) return false;
        return Objects.equals(uuid, that.uuid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid);
    }
}