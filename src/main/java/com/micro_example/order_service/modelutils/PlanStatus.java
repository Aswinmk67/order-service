package com.micro_example.order_service.modelutils;

public enum PlanStatus {
	CREATED,	//if Incharge Created
    ASSIGNED,	// if Supervisor assigned machineNo
    STARTED,	// if WorkOrder created or in other words Operator selected for Running
    RUNNING,	// when Feedback received from Machine Side
    COMPLETED	// when completed i.e PlannedQty = ProducedQty
}
