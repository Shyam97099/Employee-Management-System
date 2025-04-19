package com.employee.controller;
import com.employee.Service.impl.EmployeeService;
import com.employee.model.entity.EmployeeBE;
import com.employee.model.request.EmployeeDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService iEmployeeService;
@Operation(
        summary = "This gives us page of employee list",
        responses = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Employee fetch Success",
                        content = @Content(mediaType = "application/json", schema = @Schema(implementation = EmployeeBE.class)))
        })
    @GetMapping()
    public ResponseEntity<Page<EmployeeBE>> getPageEmployee(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "5") int pageSize,
            @RequestParam String sortBy) {
        Page<EmployeeBE> pageEmployee = iEmployeeService.getPageEmployee(pageNumber, pageSize, sortBy);
        return new ResponseEntity<>(pageEmployee, HttpStatus.OK);
    }
@Operation(
        summary = "This gives all list of Employee !",
        responses = { @ApiResponse(
                responseCode = "200",
                description = "Employee fetch Success",
                content = @Content(
                        mediaType = "application/json", schema = @Schema(implementation = EmployeeBE.class)))
        })

    @GetMapping("/all")
    public ResponseEntity<List<EmployeeBE>> getAllEmployee(){
        return new ResponseEntity<>(iEmployeeService.getAllEmployees(), HttpStatus.OK);
    }
    @Operation(
            summary = "Find the employee by id",
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Success !",
                            content = @Content(
                                    mediaType = "application/json", schema = @Schema(implementation = EmployeeBE.class)))
            })
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeBE> getEmployeeById(@PathVariable Long id){
        return new ResponseEntity<>(iEmployeeService.getEmployeeById(id), HttpStatus.OK);
    }
    @Operation(
            summary = "post employee details!",
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Success!",
                            content = @Content(
                                    mediaType = "application/json", schema = @Schema(implementation = EmployeeBE.class)))
            })
    @PostMapping
    public ResponseEntity<EmployeeBE> createEmployee(@Valid @RequestBody EmployeeDto employeeDto){
        return new ResponseEntity<>(iEmployeeService.addEmployee(employeeDto), HttpStatus.CREATED) ;
    }
@Operation(
        summary = "update the employee by id",
        responses = {
                @ApiResponse(
                        responseCode = "201",
                        description = "Employee has been updated !",
                        content = @Content(
                                mediaType = "application/json", schema = @Schema(implementation = EmployeeBE.class)))
        })
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeBE> updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeDto employeeDto){
        return new ResponseEntity<>(iEmployeeService.updateEmployee(id, employeeDto), HttpStatus.OK);
    }
    @Operation(
            summary = "delete the employee by id",
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Employee has been deleted !",
                            content = @Content(
                                    mediaType = "application/json", schema = @Schema(implementation = EmployeeBE.class)))
            })
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id){
        iEmployeeService.deleteEmployee(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

