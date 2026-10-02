package com.employee.service;
import com.employee.entity.Employee;
import com.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class EmployeeService {
 private final EmployeeRepository repository;
 public EmployeeService(EmployeeRepository repository){this.repository=repository;}
 public Employee addEmployee(Employee employee){
  if(repository.existsByEmailIgnoreCase(employee.getEmail())) throw new IllegalArgumentException("An employee with this email already exists");
  employee.setId(null); return repository.save(employee);
 }
 public List<Employee> getAllEmployees(){return repository.findAll();}
 public Employee getEmployeeById(Long id){return repository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not found with ID: "+id));}
 public Employee updateEmployee(Long id,Employee employee){
  Employee old=getEmployeeById(id);
  repository.findByEmailIgnoreCase(employee.getEmail()).filter(found->!found.getId().equals(id)).ifPresent(found->{throw new IllegalArgumentException("Another employee already uses this email");});
  old.setFirstName(employee.getFirstName()); old.setLastName(employee.getLastName()); old.setEmail(employee.getEmail());
  old.setDepartment(employee.getDepartment()); old.setDesignation(employee.getDesignation()); old.setSalary(employee.getSalary()); old.setStatus(employee.getStatus());
  return repository.save(old);
 }
 public void deleteEmployee(Long id){repository.delete(getEmployeeById(id));}
 public List<Employee> searchEmployees(String keyword){return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword,keyword,keyword);}
 public List<Employee> getEmployeesByDepartment(String department){return repository.findByDepartmentIgnoreCase(department);}
}
