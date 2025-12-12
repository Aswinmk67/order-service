package com.micro_example.order_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.micro_example.order_service.dto.InventoryResponseDto;
import com.micro_example.order_service.dto.OrderInventoryResponseDto;
import com.micro_example.order_service.feignclient.InventoryClient;
import com.micro_example.order_service.model.WorkOrder;
import com.micro_example.order_service.repository.WorkOrderRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@Service
public class WorkOrderService {
	
	@Autowired
	WorkOrderRepository orderRepository;

	@Autowired
	InventoryClient inventoryClient;
	
	//-Dserver.port=8083 -Deureka.instance.instance-id=inventory-service-2
	
	@CircuitBreaker(name = "inventoryService", fallbackMethod = "getOrderDataByFallBackMethod")
	//@Retry(name = "inventoryService", fallbackMethod = "getOrderDataByFallBackMethod")
	public OrderInventoryResponseDto getOrderData(Long orderKey) {
		WorkOrder workOrder = orderRepository.findById(orderKey).orElseThrow(() -> new RuntimeException("Order not found"));
		OrderInventoryResponseDto responseDto = new OrderInventoryResponseDto();
		responseDto.setOrderKey(workOrder.getOrderKey());
		responseDto.setOrderRecipeName(workOrder.getRecipeName());
		responseDto.setAssignedArea(workOrder.getAssignedArea());
		responseDto.setMachineNo(workOrder.getMachineNo());
		responseDto.setProducedQty(workOrder.getProducedQty());
		
		InventoryResponseDto inventoryResponseDto = inventoryClient.getBarcodesOfWorkOrder(orderKey);
		responseDto.setBarcodes(inventoryResponseDto.getBarcodes());
		return responseDto;
	}
	
	public OrderInventoryResponseDto getOrderDataByFallBackMethod(Long orderKey, Throwable throwable) {
		OrderInventoryResponseDto fallbackResponse = new OrderInventoryResponseDto();
        fallbackResponse.setOrderKey(orderKey);
        fallbackResponse.setOrderRecipeName("fallback recipe");
        fallbackResponse.setAssignedArea("fallback area");
        fallbackResponse.setMachineNo("fallback machine");
        fallbackResponse.setProducedQty(orderKey);
        fallbackResponse.setBarcodes(List.of("Inventory service unavailable"));
        return fallbackResponse;
	}
}
