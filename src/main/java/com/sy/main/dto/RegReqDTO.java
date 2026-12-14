package com.sy.main.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class RegReqDTO {

@NotBlank(message = "First name is required")
@Size(max = 50, message = "First name must be at most 50 characters")
private String firstName;

@NotBlank(message = "Last name is required")
@Size(max = 50, message = "Last name must be at most 50 characters")
private String lastName;

@NotBlank(message = "Email is required")
@Email(message = "Email must be a valid address")
private String email;

@NotBlank(message = "Password is required")
@Size(min = 8, message = "Password must be at least 8 characters")
private String password;

@NotBlank(message = "Phone is required")
@Pattern(regexp = "^[6-9]\\d{9}$", message = "Phone must be a valid 10-digit Indian mobile number")
private String phone;

@NotNull(message = "Date of birth is required")
@Past(message = "Date of birth must be in the past")
private LocalDate dateOfBirth;

@NotBlank(message = "Gender is required")
private String gender;

public RegReqDTO() {}

public String getFirstName() { return firstName; }
public void setFirstName(String firstName) { this.firstName = firstName; }

public String getLastName() { return lastName; }
public void setLastName(String lastName) { this.lastName = lastName; }

public String getEmail() { return email; }
public void setEmail(String email) { this.email = email; }

public String getPassword() { return password; }
public void setPassword(String password) { this.password = password; }

public String getPhone() { return phone; }
public void setPhone(String phone) { this.phone = phone; }

public LocalDate getDateOfBirth() { return dateOfBirth; }
public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

public String getGender() { return gender; }
public void setGender(String gender) { this.gender = gender; }
}