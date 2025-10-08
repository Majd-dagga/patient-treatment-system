
package com.iug.patient.api;

import com.iug.patient.dto.CreatePatientRequest;
import com.iug.patient.model.Patient;
import com.iug.patient.repo.PatientRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {
    private final PatientRepository repo;
    public PatientController(PatientRepository repo) { this.repo = repo; }

    @PostMapping
    public ResponseEntity<Patient> create(@Valid @RequestBody CreatePatientRequest req) {
        Patient p = new Patient();
        p.setNationalId(req.getNationalId());
        p.setFullName(req.getFullName());
        p.setPhone(req.getPhone());
        p.setEmail(req.getEmail());
        return ResponseEntity.status(201).body(repo.save(p));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
