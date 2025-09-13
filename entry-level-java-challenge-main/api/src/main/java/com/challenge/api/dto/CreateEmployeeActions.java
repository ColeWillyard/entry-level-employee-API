
package com.challenge.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

/**
 * ------------------------------------------------------------------------
 * CreateEmployeeActions
 * ------------------------------------------------------------------------
 * Inbound employee resource handling
 *
 * The minimal required to be input from clients to create an Employee is within this DTO
 *
 * UUID can optionally be provided by the client, else it is created. Format and uniqueness
 * is validated in the service layer. (I was unsure if the requested implementation wanted this
 * feature, so I added it just incase.) UUIDs will be kept as a STRING for validation later.
 *
 * Dates are of INSTANT type and validation of TerminationDate >= HireDate will be done in
 * ErrorHandling
 * ----------------------------------------------------------------------
 */
@NoArgsConstructor
public class CreateEmployeeActions {

    // client supplied UUID OPTIONAL (created later if not supplied)
    @Setter
    @Getter
    private String uuid;

    // normalization of first name occurs in service
    // non-null first name REQUIRED
    @Setter
    @Getter
    @NotBlank(message = "Employee first name is required.")
    private String firstName;

    // normalization of last name occurs in service
    // non-null last name REQUIRED
    @Setter
    @Getter
    @NotBlank(message = "Employee last name is required.")
    private String lastName;

    // validation of email occurs in service
    // non-null and validated email REQUIRED
    @Setter
    @Getter
    @NotBlank(message = "Employee email is required.")
    @Email(message = "Email must be in valid shape (example@emailservice.com).")
    private String email;

    // non-null hire-date REQUIRED
    @Setter
    @Getter
    @NotNull(message = "Valid Employee hire-date is required.")
    private Instant contractHireDate;

    // possibly-null termination-date OPTIONAL
    @Setter
    @Getter
    private Instant contractTerminationDate;

    @Getter
    @Setter
    private String jobTitle;

    @Getter
    @Setter
    private Integer age;

    @Getter
    @Setter
    private Integer salary;
}