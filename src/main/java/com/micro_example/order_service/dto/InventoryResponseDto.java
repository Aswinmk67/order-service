package com.micro_example.order_service.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class InventoryResponseDto {
	
	private List<String> barcodes;
	
	public InventoryResponseDto(List<String> barcodes) {
		//super();
		this.barcodes = barcodes;
	}

	public List<String> getBarcodes() {
		return barcodes;
	}

	public void setBarcodes(List<String> barcodes) {
		this.barcodes = barcodes;
	}		
}
