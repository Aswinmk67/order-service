package com.micro_example.order_service.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Data
public class Bom {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long bomId;
	
	@NotBlank(message = "Bom name is required")
	private String bomName;
	private String bomVersion;
	private String isActive;
	
	@Positive(message = "Bom quantity must be greater than Zero")
	private double bomQty;	//Quantity for Producing 1 product
	private LocalDateTime createdAt;
	private String createdBy;
	private LocalDateTime updatedAt;
	private String bomItem1;
	private String bomItem2;
	private String bomItem3;
	private String bomItem4;
	
	@PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
