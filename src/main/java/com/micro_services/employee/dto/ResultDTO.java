package com.micro_services.employee.dto;

import lombok.Data;

@Data
public class ResultDTO {
	
	private String code;
	private String msg;
	private Object data;

}
