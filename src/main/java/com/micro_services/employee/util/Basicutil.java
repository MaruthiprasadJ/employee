package com.micro_services.employee.util;

import com.micro_services.employee.dto.ResultDTO;

public class Basicutil {
	
	public static ResultDTO prepareResponseObject(String code, String msg, Object data) {
		ResultDTO resultDTO = new ResultDTO();
		resultDTO.setCode(code);
		resultDTO.setMsg(msg);
		resultDTO.setData(data);
		return resultDTO;
	}

}
