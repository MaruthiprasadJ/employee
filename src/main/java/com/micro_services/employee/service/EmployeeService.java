package com.micro_services.employee.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.micro_services.employee.dto.EmployeeDTO;
import com.micro_services.employee.dto.ResultDTO;

@Service
public interface EmployeeService {

	ResultDTO createEmployee(List<EmployeeDTO> listEmployeeDTO);

	ResultDTO updateEmployee(String id, EmployeeDTO employeeDTO);

	ResultDTO getEmployeeById(String id);

	ResultDTO findAllEmployee();

	ResultDTO deleteEmployeeById(String id);

	ResultDTO getEmployeeByAddressId(List<String> addressIds);

}
