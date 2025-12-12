package com.micro_example.order_service.feignclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.micro_example.order_service.dto.InventoryResponseDto;

@FeignClient(name = "inventory-service")	//, url = "http://localhost:8082"
public interface InventoryClient {

	@GetMapping("inventory/api/v1/barcodes/{orderKey}")
	InventoryResponseDto getBarcodesOfWorkOrder(@PathVariable("orderKey") Long orderKey);
}
