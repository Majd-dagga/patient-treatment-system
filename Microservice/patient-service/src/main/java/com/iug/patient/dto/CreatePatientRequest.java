
package com.iug.patient.dto;

import jakarta.validation.constraints.NotBlank;

public class CreatePatientRequest {
    @NotBlank
    private String nationalId;
    @NotBlank
    private String fullName;
    private String phone;
    private String email;

    public String getNationalId() { return nationalId; }
    public void setNationalId(String nationalId) { this.nationalId = nationalId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
