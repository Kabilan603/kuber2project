package com.example.kuberbackend.model;




import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "investment_requests")
public class InvestmentResponse {   // ✅ Renamed class

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullname;
    private String email;
    private String phone;

    @Column(name = "investment_amount")
    private Double investmentAmount;

    @Column(name = "investment_slab")
    private String investmentSlab;

    @Column(name = "investment_period_months")
    private Integer investmentPeriodMonths;

    @Column(length = 1000)
    private String message;

    private String status; // PENDING, APPROVED, REJECTED, BLOCKED

    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    public InvestmentResponse() {}

    public InvestmentResponse(String fullname, String email, String phone,
                              Double investmentAmount, String investmentSlab,
                              Integer investmentPeriodMonths, String message,
                              String status, OffsetDateTime createdAt) {
        this.fullname = fullname;
        this.email = email;
        this.phone = phone;
        this.investmentAmount = investmentAmount;
        this.investmentSlab = investmentSlab;
        this.investmentPeriodMonths = investmentPeriodMonths;
        this.message = message;
        this.status = status;
        this.createdAt = createdAt;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public Double getInvestmentAmount() {
		return investmentAmount;
	}

	public void setInvestmentAmount(Double investmentAmount) {
		this.investmentAmount = investmentAmount;
	}

	public String getInvestmentSlab() {
		return investmentSlab;
	}

	public void setInvestmentSlab(String investmentSlab) {
		this.investmentSlab = investmentSlab;
	}

	public Integer getInvestmentPeriodMonths() {
		return investmentPeriodMonths;
	}

	public void setInvestmentPeriodMonths(Integer investmentPeriodMonths) {
		this.investmentPeriodMonths = investmentPeriodMonths;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}

    // Getters & Setters ...
}
