package com.example.kuberbackend.controller;



import com.example.kuberbackend.model.SignupAdmin;
import com.example.kuberbackend.repository.SignupAdminRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class SignupAdminController {

    private final SignupAdminRepository signupAdminRepository;

    public SignupAdminController(SignupAdminRepository signupAdminRepository) {
        this.signupAdminRepository = signupAdminRepository;
    }

    // ✅ Get all signup requests
    @GetMapping("/users")
    public List<SignupAdmin> getAllRequests() {
        return signupAdminRepository.findAll();
    }
    @PostMapping("/signup")
    public ResponseEntity<SignupAdmin> createSignup(@RequestBody SignupAdmin request) {
        // Ensure initial status is PENDING
        if (request.getMemberStatus() == null || request.getMemberStatus().isEmpty()) {
            request.setMemberStatus("PENDING");
        }
        SignupAdmin saved = signupAdminRepository.save(request);
        return ResponseEntity.created(URI.create("/api/admin/users/" + saved.getId())).body(saved);
    }
    
    // Update status (Approve, Reject, Block)
    // Accepts JSON like: { "status": "APPROVED" }
    @PutMapping("/users/{id}/status")
    public ResponseEntity<SignupAdmin> updateStatus(@PathVariable Long id,
                                                    @RequestBody Map<String, String> body) {
        Optional<SignupAdmin> userOpt = signupAdminRepository.findById(id);
        if (!userOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        String newStatus = null;
        if (body != null) {
            // support either "status" (frontend) or "memberStatus" keys
            if (body.containsKey("status")) newStatus = body.get("status");
            else if (body.containsKey("memberStatus")) newStatus = body.get("memberStatus");
        }

        if (newStatus == null || newStatus.trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        SignupAdmin user = userOpt.get();
        user.setMemberStatus(newStatus.trim().toUpperCase());
        SignupAdmin saved = signupAdminRepository.save(user);

        return ResponseEntity.ok(saved);
    }
    // ✅ Delete request
    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteRequest(@PathVariable Long id) {
        if (signupAdminRepository.existsById(id)) {
            signupAdminRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

