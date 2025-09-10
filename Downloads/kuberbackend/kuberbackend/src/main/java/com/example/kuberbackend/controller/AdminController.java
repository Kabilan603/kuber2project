package com.example.kuberbackend.controller;


import org.springframework.web.bind.annotation.*;

import com.example.kuberbackend.model.InvestmentResponse;
import com.example.kuberbackend.service.InvestmentResponseService;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin/investments")
@CrossOrigin(origins = "*")
public class AdminController {

    private final InvestmentResponseService service;

    public AdminController(InvestmentResponseService service) {
        this.service = service;
    }

    @PostMapping
    public InvestmentResponse createResponse(@RequestBody InvestmentResponse response) {
       return service.createResponse(response);
        
    }

    @GetMapping
    public List<InvestmentResponse> getAllResponses() {
        return service.getAllResponses();
        
    }

    @PutMapping("/{id}/status")
    public Optional<InvestmentResponse> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return service.updateStatus(id, body.get("status"));
    }

    @DeleteMapping("/{id}")
    public void deleteResponse(@PathVariable Long id) {
        service.deleteResponse(id);
    }
}
