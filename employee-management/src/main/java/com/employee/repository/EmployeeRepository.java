package com.employee.repository;
import com.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
 List<Employee> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String firstName,String lastName,String email);
 List<Employee> findByDepartmentIgnoreCase(String department);
 boolean existsByEmailIgnoreCase(String email);
 Optional<Employee> findByEmailIgnoreCase(String email);
}
