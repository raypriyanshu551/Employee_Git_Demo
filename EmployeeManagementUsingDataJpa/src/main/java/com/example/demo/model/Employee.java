package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.Data;
import lombok.NoArgsConstructor;




@Entity
@Table(name = "cts_emp_info")
@Data //@Setter @Getter @RequiredArgsConstructor @ToString @
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

	@Id
	@Column(name = "empno")
	@Min(value = 1, message = "Emp Id cannot Be -ve")
	private int empId;
	@NotBlank(message = "name cannot be Empty/Blank/Null")
	@Column(name = "ename", nullable = false, length = 10)
	@Size(min = 6, max = 15, message = "Name Length must be (10)")
	private String empName;
	@Min(value = 10000, message = "Salary cannot be below 1000")
	@Max(value = 100000, message = "Salary cannot be above 100000")
	private int empSal;
	@NotEmpty(message = "Designation cannot null/empty")
	private String empDesg;

	

}
