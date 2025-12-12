package com.micro_example.order_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.micro_example.order_service.dto.OrderInventoryResponseDto;
import com.micro_example.order_service.service.WorkOrderKafkaProducerService;
import com.micro_example.order_service.service.WorkOrderService;

@RestController
@RequestMapping("/order/api/v1")
public class WorkOrderController {
	@Autowired
	WorkOrderService orderService;
	
	@Autowired
	WorkOrderKafkaProducerService kafkaProducerService;

	@GetMapping("/wo-order/{id}")
	public OrderInventoryResponseDto getOrderData(@PathVariable Long id) {
		OrderInventoryResponseDto responseDto = orderService.getOrderData(id);
		kafkaProducerService.send(responseDto);
		return responseDto;
	}
}
