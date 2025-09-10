package com.example.kuberbackend.service;


import org.springframework.stereotype.Service;

import com.example.kuberbackend.model.InvestmentResponse;
import com.example.kuberbackend.repository.InvestmentResponseRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class InvestmentResponseService {

    private final InvestmentResponseRepository repository;

    public InvestmentResponseService(InvestmentResponseRepository repository) {
        this.repository = repository;
    }

    public InvestmentResponse createResponse(InvestmentResponse response) {
        response.setStatus("PENDING");
        response.setCreatedAt(OffsetDateTime.now());
        return repository.save(response);
    }

    public List<InvestmentResponse> getAllResponses() {
        return repository.findAll();
    }

    public Optional<InvestmentResponse> updateStatus(Long id, String status) {
        return repository.findById(id).map(resp -> {
            resp.setStatus(status);
            return repository.save(resp);
        });
    }

    // Delete response
    public boolean deleteResponse(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

	public Object getApprovedResponses() {
		// TODO Auto-generated method stub
		return null;
	}
	   // ✅ Fetch approved user details
    public List<InvestmentResponse> findByEmailAndStatus(String email, String status) {
        return repository.findByEmailAndStatus(email, status);
    }

    }
