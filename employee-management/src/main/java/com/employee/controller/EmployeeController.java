package com.employee.controller;
import com.employee.entity.Employee;
import com.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
 private final EmployeeService service;
 public EmployeeController(EmployeeService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Employee add(@Valid @RequestBody Employee employee){return service.addEmployee(employee);}
 @GetMapping public List<Employee> all(){return service.getAllEmployees();}
 @GetMapping("/{id}") public Employee one(@PathVariable Long id){return service.getEmployeeById(id);}
 @PutMapping("/{id}") public Employee update(@PathVariable Long id,@Valid @RequestBody Employee employee){return service.updateEmployee(id,employee);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.deleteEmployee(id);}
 @GetMapping("/search") public List<Employee> search(@RequestParam String keyword){return service.searchEmployees(keyword);}
 @GetMapping("/department/{department}") public List<Employee> department(@PathVariable String department){return service.getEmployeesByDepartment(department);}
}
