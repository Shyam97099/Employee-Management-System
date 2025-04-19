package com.employee.Service;
import com.employee.model.entity.EmployeeBE;
import com.employee.model.request.EmployeeDto;
import org.springframework.data.domain.Page;


import java.util.List;

public interface IEmployeeService {
    List<EmployeeBE> getAllEmployees();
    EmployeeBE getEmployeeById(Long id);
    EmployeeBE addEmployee(EmployeeDto employeeDto);
    EmployeeBE updateEmployee(Long id, EmployeeDto employeeDto);
    void deleteEmployee(Long id);
     Page<EmployeeBE> getPageEmployee(int pageNumber, int pageSize, String sortBy);
}
