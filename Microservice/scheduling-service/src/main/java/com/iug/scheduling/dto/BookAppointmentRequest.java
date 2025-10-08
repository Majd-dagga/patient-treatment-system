
package com.iug.scheduling.dto;

import jakarta.validation.constraints.NotBlank;

public class BookAppointmentRequest {
    @NotBlank
    private Long patientId;
    @NotBlank
    private String doctorId;
    @NotBlank
    private String slot;
    private String reason;

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public String getSlot() { return slot; }
    public void setSlot(String slot) { this.slot = slot; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
