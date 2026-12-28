package com.example.demo;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class EmployeeRunner implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;

    public EmployeeRunner(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void run(String... args) {
        employeeRepository.save(new Employee("Alice Johnson", "alice@example.com", "IT", 70000));
        employeeRepository.save(new Employee("Bob Smith", "bob@example.com", "HR", 55000));
        employeeRepository.save(new Employee("Carol Davis", "carol@example.com", "IT", 85000));

        System.out.println("Find by email:");
        employeeRepository.findByEmail("alice@example.com")
                .ifPresent(e -> System.out.println(e.getFullName()));

        System.out.println("Find by department IT:");
        employeeRepository.findByDepartment("IT")
                .forEach(e -> System.out.println(e.getFullName()));

        System.out.println("Find salary greater than 60000:");
        employeeRepository.findBySalaryGreaterThan(60000)
                .forEach(e -> System.out.println(e.getFullName()));

        System.out.println("Find name containing 'dav':");
        employeeRepository.findByFullNameContainingIgnoreCase("dav")
                .forEach(e -> System.out.println(e.getFullName()));

        System.out.println("Employees with salary > 60000:");
        System.out.println("sharathraj");
        employeeRepository.findEmployeesWithSalaryGreaterThan(60000)
                .forEach(emp -> System.out.println(emp.getFullName()+ " - " + emp.getSalary()));
    }
}