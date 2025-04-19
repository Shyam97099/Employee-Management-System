package com.employee.Service.impl;
import com.employee.Service.IEmployeeService;
//import com.employee.exception.EmployeeCustomException;
import com.employee.exception.EmployeeCustomException;
import com.employee.model.entity.EmployeeBE;
import com.employee.model.request.EmployeeDto;
import com.employee.repository.IEmployeeRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import static com.employee.constants.EmployeeConstants.*;
@Service
public class EmployeeService implements IEmployeeService {
    private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);
    @Autowired
    private IEmployeeRepository iEmployeeRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Override
    public List<EmployeeBE> getAllEmployees() {
        log.info("getAllEmployees");
        return iEmployeeRepository.findAll();
    }
    @Override
    public EmployeeBE getEmployeeById(Long id) {
        Optional<EmployeeBE> employeeBE= iEmployeeRepository.findById(id);
        if(employeeBE.isEmpty()) {
            throw new EmployeeCustomException(EMPLOYEE_NOT_FOUND, HttpStatus.NOT_FOUND); }
        return employeeBE.get();
    }
    @Override
    public EmployeeBE addEmployee(EmployeeDto employeeDto) {
        if(isEmployeeExist(employeeDto.getEmailAddress()))
        { throw new EmployeeCustomException(EMPLOYEE_EXIST, HttpStatus.CONFLICT); }
        log.info("saving employee: {}", employeeDto.getName());
        EmployeeBE employeeBE = modelMapper.map(employeeDto, EmployeeBE.class);
        return iEmployeeRepository.save(employeeBE);
    }
    @Override
    public EmployeeBE updateEmployee(Long id, EmployeeDto employeeDto) {
        if(!isEmployeeExist(employeeDto.getEmailAddress())){
            throw new EmployeeCustomException(EMPLOYEE_NOT_FOUND_EMAIL + employeeDto.getEmailAddress(), HttpStatus.NOT_FOUND);
        }
        log.info("employee updated for id: {}, name: {}",id, employeeDto.getName());
        EmployeeBE  employeeBE = modelMapper.map(employeeDto, EmployeeBE.class);
        employeeBE.setId(id);
        return iEmployeeRepository.save(employeeBE);
    }
    @Override
    public void deleteEmployee(Long id) {
        log.info("employee deleted successfully.");
        iEmployeeRepository.deleteById(id);
    }
    @Override
    public Page<EmployeeBE> getPageEmployee(int pageNumber, int pageSize, String sortBy) {
       String[] sortArray = sortBy.split(",");
//     sortBy=name,asc
        Pageable pageable = PageRequest.of(
                pageNumber,
                pageSize,
                Sort.by(Sort.Direction.fromString(sortArray[1].trim()), sortArray[0].trim())
                );

        return iEmployeeRepository.findAll(pageable);
    }
    public boolean isEmployeeExist(String emailAddress) {
        log.info("isEmployeeExist");
        log.debug("employee alredy exist:");
        return iEmployeeRepository.existsByEmailAddress(emailAddress);
    }
}
