package com.micro_example.order_service.model;

import java.time.LocalDateTime;

import com.micro_example.order_service.modelutils.PlanStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ForeignKey;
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
public class ProductionPlan {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long planId;
	
	private String recipeName;
	
	@Enumerated(EnumType.STRING)
	private PlanStatus planStatus;	// enum - CREATED, ASSIGNED, STARTED, RUNNING, COMPLETED
	
	@ManyToOne
	@JoinColumn(name = "bom_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_productionplan_bom",
                    foreignKeyDefinition = "FOREIGN KEY (bom_id) REFERENCES bom(id) ON DELETE CASCADE")
	)
	private Bom bom;			// from BOM Class
	
	@OneToOne
	@JoinColumn(name = "order_id")
	private WorkOrder workOrder;		// from WorkOrder class
	
	private Long plannedQty;
	private String assignedArea;
	private String machineNo;		// assigned by Supervisor
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private String createdBy;	//Incharge, Admin
	private String updatedBy;	//Incharge, Admin
	private String assignedBy;	//Supervisor
	private LocalDateTime assignedAt;
	
	@PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        planStatus = PlanStatus.CREATED;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
