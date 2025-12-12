package com.micro_example.order_service.model;

import java.time.LocalDateTime;

import com.micro_example.order_service.modelutils.OrderStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Data;

@Entity
@Data
public class WorkOrder {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long orderKey;
	
	private String recipeName;
	private String bomName;
	
	@Enumerated(EnumType.STRING)
	private OrderStatus orderStatus;	// 	enum - STARTED, RUNNING, COMPLETED
	
	@ManyToOne
	@JoinColumn(name = "bom_id")
	private Bom bom;			// from BOM Class
	
	@OneToOne
    @JoinColumn(name = "plan_id", unique = true)
    private ProductionPlan plan;
	
	private Long plannedQty;
	private Long producedQty;
	private String assignedArea;
	private String machineNo;	
	private LocalDateTime createdAt;
	private String createdBy;	//Operator who selected for Running or downloaded.
	private LocalDateTime updatedAt;
	
	public Long getOrderKey() {
		return orderKey;
	}

	public void setOrderKey(Long orderKey) {
		this.orderKey = orderKey;
	}

	public String getRecipeName() {
		return recipeName;
	}

	public void setRecipeName(String recipeName) {
		this.recipeName = recipeName;
	}

	public String getBomName() {
		return bomName;
	}

	public void setBomName(String bomName) {
		this.bomName = bomName;
	}

	public OrderStatus getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(OrderStatus orderStatus) {
		this.orderStatus = orderStatus;
	}

	public Bom getBom() {
		return bom;
	}

	public void setBom(Bom bom) {
		this.bom = bom;
	}

	public ProductionPlan getPlan() {
		return plan;
	}

	public void setPlan(ProductionPlan plan) {
		this.plan = plan;
	}

	public Long getPlannedQty() {
		return plannedQty;
	}

	public void setPlannedQty(Long plannedQty) {
		this.plannedQty = plannedQty;
	}

	public Long getProducedQty() {
		return producedQty;
	}

	public void setProducedQty(Long producedQty) {
		this.producedQty = producedQty;
	}

	public String getAssignedArea() {
		return assignedArea;
	}

	public void setAssignedArea(String assignedArea) {
		this.assignedArea = assignedArea;
	}

	public String getMachineNo() {
		return machineNo;
	}

	public void setMachineNo(String machineNo) {
		this.machineNo = machineNo;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	@PrePersist
	protected void onCreate() {
		createdAt =  LocalDateTime.now();
		orderStatus = OrderStatus.STARTED;
	}
	
	@PreUpdate
	protected void onUpdate() {
		updatedAt = LocalDateTime.now();
	}
}
