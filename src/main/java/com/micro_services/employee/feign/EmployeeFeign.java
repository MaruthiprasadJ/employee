package com.micro_services.employee.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.micro_services.employee.dto.ResultDTO;

@FeignClient("ADDRESS")
public interface EmployeeFeign {
	
	@GetMapping("/api/v.1/address/list/{id}")
	public ResponseEntity<ResultDTO> getAddressbyId(@PathVariable("id") String id);

}
