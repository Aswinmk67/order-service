package com.micro_example.order_service.service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import com.micro_example.order_service.dto.OrderCompletedSchema;
import com.micro_example.order_service.dto.OrderInventoryResponseDto;

@Service
public class WorkOrderKafkaProducerService {
	
	@Autowired
	KafkaTemplate<String, OrderCompletedSchema> template;
	
	@Value("${topic.name}")
	private String TOPIC_NAME;
	
	public void send(OrderInventoryResponseDto orderInventoryResponseDto) {
		OrderCompletedSchema schema =  new OrderCompletedSchema();
		schema.setOrderKey(orderInventoryResponseDto.getOrderKey());
		schema.setOrderRecipeName(orderInventoryResponseDto.getOrderRecipeName());
		schema.setAssignedArea(orderInventoryResponseDto.getAssignedArea());
		schema.setMachineNo(orderInventoryResponseDto.getMachineNo());
		schema.setBarcodes(
				orderInventoryResponseDto.getBarcodes()
		        .stream()
		        .map(s -> (CharSequence) s)
		        .toList()
				);
		
		CompletableFuture<SendResult<String, OrderCompletedSchema>> future = template.send(TOPIC_NAME, UUID.randomUUID().toString(), schema);
		
		future.whenComplete((result, exception)->{
			if(exception==null) {
				System.out.println("Sent message : "+ schema + " with Offset : "+ result.getRecordMetadata().offset());
			}else {
				System.out.println("Not message sent : "+ schema + " due to : "+ exception.getMessage());
			}
		});
		
	}
}
