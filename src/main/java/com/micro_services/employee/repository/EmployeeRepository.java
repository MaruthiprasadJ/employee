package com.micro_services.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.micro_services.employee.dataObject.EmployeeDO;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeDO, String>{

	List<EmployeeDO> findByAddressIdIn(List<String> addressIds);

}
