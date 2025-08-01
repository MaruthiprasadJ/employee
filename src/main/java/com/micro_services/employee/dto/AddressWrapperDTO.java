package com.micro_services.employee.dto;

import lombok.Data;

@Data
public class AddressWrapperDTO {
	
	private String id;
	
	private String street;

	private String area;

	private String city;

	private String state;

	private String pincode;
	
	private String addressType;

}
