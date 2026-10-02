package com.employee.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name="employees")
public class Employee {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank(message="First name is required") @Column(nullable=false) private String firstName;
 @NotBlank(message="Last name is required") @Column(nullable=false) private String lastName;
 @Email(message="Enter a valid email") @NotBlank(message="Email is required") @Column(nullable=false,unique=true) private String email;
 @NotBlank(message="Department is required") @Column(nullable=false) private String department;
 private String designation;
 @NotNull(message="Salary is required") @PositiveOrZero(message="Salary cannot be negative") @Column(nullable=false) private Double salary;
 @NotBlank(message="Status is required") @Column(nullable=false) private String status="Active";
 public Employee() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getFirstName(){return firstName;} public void setFirstName(String v){firstName=v;}
 public String getLastName(){return lastName;} public void setLastName(String v){lastName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
 public String getDesignation(){return designation;} public void setDesignation(String v){designation=v;}
 public Double getSalary(){return salary;} public void setSalary(Double v){salary=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
