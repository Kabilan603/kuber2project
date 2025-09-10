package com.example.kuberbackend.repository;




import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.kuberbackend.model.InvestmentResponse;

@Repository
public interface InvestmentResponseRepository extends JpaRepository<InvestmentResponse, Long> {
	
	 List<InvestmentResponse> findByStatus(String status);

	List<InvestmentResponse> findByEmailAndStatus(String email, String string);
	
	 
}


