package com.micro_services.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.micro_services.employee.dto.EmployeeDTO;
import com.micro_services.employee.dto.ResultDTO;
import com.micro_services.employee.service.EmployeeService;

@RestController
@RequestMapping("/api/v.1")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/employee/save")
	public ResponseEntity<ResultDTO> createEmployee(@RequestBody List<EmployeeDTO> listEmployeeDTO){
		return new ResponseEntity<ResultDTO>(employeeService.createEmployee(listEmployeeDTO), HttpStatus.OK);
	}
	
	@PutMapping("/employee/update/{id}")
	public ResponseEntity<ResultDTO> updateEmployee(@PathVariable("id") String id, @RequestBody EmployeeDTO employeeDTO) {
		return new ResponseEntity<ResultDTO>(employeeService.updateEmployee(id, employeeDTO), HttpStatus.OK);
	}
	
	@GetMapping("/employee/list/{id}")
	public ResponseEntity<ResultDTO> getEmployeeById(@PathVariable("id") String id){
		return new ResponseEntity<ResultDTO>(employeeService.getEmployeeById(id),HttpStatus.OK);
	}
	
	@PostMapping("/employee/list")
	public ResponseEntity<ResultDTO> findAllEmployee(){
		return new ResponseEntity<ResultDTO>(employeeService.findAllEmployee(),HttpStatus.OK);
	}
	
	@DeleteMapping("/employee/{id}")
	public ResponseEntity<ResultDTO> deleteEmployeeById(@PathVariable("id") String id){
		return new ResponseEntity<ResultDTO>(employeeService.deleteEmployeeById(id),HttpStatus.OK);
	}
	
	@GetMapping("/employee/address/list")
	public ResponseEntity<ResultDTO> getEmployeeByAddressId(@RequestParam("addressIds") List<String> addressIds){
		return new ResponseEntity<ResultDTO>(employeeService.getEmployeeByAddressId(addressIds),HttpStatus.OK);
	}

}
