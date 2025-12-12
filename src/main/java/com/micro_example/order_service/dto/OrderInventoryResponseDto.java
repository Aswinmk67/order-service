package com.micro_example.order_service.dto;

import java.util.List;

import lombok.Data;

@Data
public class OrderInventoryResponseDto {

	public Long getOrderKey() {
		return orderKey;
	}
	public void setOrderKey(Long orderKey) {
		this.orderKey = orderKey;
	}
	public String getOrderRecipeName() {
		return orderRecipeName;
	}
	public void setOrderRecipeName(String orderRecipeName) {
		this.orderRecipeName = orderRecipeName;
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
	public List<String> getBarcodes() {
		return barcodes;
	}
	public void setBarcodes(List<String> barcodes) {
		this.barcodes = barcodes;
	}
	private Long orderKey;
	private String orderRecipeName;
	private Long producedQty;
	private String assignedArea;
	private String machineNo;	
	private List<String> barcodes;
}
