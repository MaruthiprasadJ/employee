package com.micro_services.employee.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.micro_services.employee.constants.EmployeeConstants;
import com.micro_services.employee.dataObject.EmployeeDO;
import com.micro_services.employee.dto.AddressWrapperDTO;
import com.micro_services.employee.dto.EmployeeDTO;
import com.micro_services.employee.dto.ResultDTO;
import com.micro_services.employee.feign.EmployeeFeign;
import com.micro_services.employee.repository.EmployeeRepository;
import com.micro_services.employee.service.EmployeeService;
import com.micro_services.employee.util.Basicutil;

@Service
public class EmployeeServiceImpl extends Basicutil implements EmployeeService{
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private EmployeeFeign employeeFeign;
	
	@Autowired
	private ObjectMapper objectMapper;

	@Override
	public ResultDTO createEmployee(List<EmployeeDTO> listEmployeeDTO) {
		List<EmployeeDO> listemployeeDO = new ArrayList<>();
		for(EmployeeDTO employeeDTO : listEmployeeDTO) {
			ResponseEntity<ResultDTO> addressbyId = employeeFeign.getAddressbyId(employeeDTO.getAddressId());
			ResultDTO response = addressbyId.getBody();
			AddressWrapperDTO addressWrapperDTO = objectMapper.convertValue(response.getData(), AddressWrapperDTO.class);
			EmployeeDO employeeDO = new EmployeeDO();
			employeeDO.setEmployeeName(employeeDTO.getEmployeeName());
			employeeDO.setEmployeeCode(employeeDTO.getEmployeeCode());
			employeeDO.setPhoneNumber(employeeDTO.getPhoneNumber());
			employeeDO.setAddressId(employeeDTO.getAddressId());
			employeeDO.setAddressType(addressWrapperDTO.getAddressType());
			listemployeeDO.add(employeeDO);
		}
		List<EmployeeDO> employeeList = employeeRepository.saveAll(listemployeeDO);
		return prepareResponseObject(EmployeeConstants.success_code, EmployeeConstants.success_msg, employeeList);
	}

	@Override
	public ResultDTO updateEmployee(String id, EmployeeDTO employeeDTO) {
		if(!employeeRepository.existsById(id)) {
			return prepareResponseObject(EmployeeConstants.dose_not_exist_code, EmployeeConstants.dose_not_exist_msg, null);
		}
		EmployeeDO employeeDO = employeeRepository.findById(id).get();
		ResponseEntity<ResultDTO> addressbyId = employeeFeign.getAddressbyId(employeeDTO.getAddressId());
		ResultDTO response = addressbyId.getBody();
		AddressWrapperDTO addressWrapperDTO = objectMapper.convertValue(response.getData(), AddressWrapperDTO.class);
		employeeDO.setId(id);
		employeeDO.setEmployeeName(employeeDTO.getEmployeeName());
		employeeDO.setEmployeeCode(employeeDTO.getEmployeeCode());
		employeeDO.setPhoneNumber(employeeDTO.getPhoneNumber());
		employeeDO.setAddressId(employeeDTO.getAddressId());
		employeeDO.setAddressType(addressWrapperDTO.getAddressType());
		EmployeeDO employee = employeeRepository.save(employeeDO);
		return prepareResponseObject(EmployeeConstants.success_code, EmployeeConstants.success_msg, employee);
	}

	@Override
	public ResultDTO getEmployeeById(String id) {
		if (!employeeRepository.existsById(id)) {
			return prepareResponseObject(EmployeeConstants.dose_not_exist_code, EmployeeConstants.dose_not_exist_msg, null);
		}
		EmployeeDO employeeDO = employeeRepository.findById(id).get();
		return prepareResponseObject(EmployeeConstants.success_code, EmployeeConstants.success_msg, employeeDO);
	}

	@Override
	public ResultDTO findAllEmployee() {
		List<EmployeeDO> employeeList = employeeRepository.findAll();
		return prepareResponseObject(EmployeeConstants.success_code, EmployeeConstants.success_msg, employeeList);
	}
	
	@Override
	public ResultDTO deleteEmployeeById(String id) {
		if (!employeeRepository.existsById(id)) {
			return prepareResponseObject(EmployeeConstants.dose_not_exist_code, EmployeeConstants.dose_not_exist_msg, null);
		}
		employeeRepository.deleteById(id);
		return prepareResponseObject(EmployeeConstants.success_code, EmployeeConstants.success_msg, null);
	}

	@Override
	public ResultDTO getEmployeeByAddressId(List<String> addressIds) {
		List<EmployeeDO> employeeList = employeeRepository.findByAddressIdIn(addressIds);
		return prepareResponseObject(EmployeeConstants.success_code, EmployeeConstants.success_msg, employeeList);
	}

}
