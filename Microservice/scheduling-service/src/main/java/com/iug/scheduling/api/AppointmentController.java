
package com.iug.scheduling.api;

import com.iug.scheduling.dto.BookAppointmentRequest;
import com.iug.scheduling.model.Appointment;
import com.iug.scheduling.repo.AppointmentRepository;
import com.iug.scheduling.client.PatientClient;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {
    private final AppointmentRepository repo;
    public AppointmentController(AppointmentRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Appointment> book(@Valid @RequestBody BookAppointmentRequest req) {
            try { patientClient.findById(req.getPatientId()); } catch (Exception e) { return ResponseEntity.badRequest().build(); }
        Appointment a = new Appointment(null, req.getPatientId(), req.getDoctorId(), req.getSlot(), req.getReason(), "BOOKED");
        return ResponseEntity.status(201).body(repo.save(a));
    }

    
@GetMapping("/{id}")
public ResponseEntity<Appointment> get(@PathVariable Long id) {
    return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
}

}
