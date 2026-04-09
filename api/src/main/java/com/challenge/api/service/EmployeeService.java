package com.challenge.api.service;

import com.challenge.api.controller.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final Map<UUID, Employee> employeeStore = new ConcurrentHashMap<>();

    public EmployeeService() {
        seedSampleEmployee();
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeStore.values());
    }

    public Optional<Employee> getEmployeeByUuid(UUID uuid) {
        return Optional.ofNullable(employeeStore.get(uuid));
    }

    public Employee createEmployee(CreateEmployeeRequest requestBody) {
        validateCreateRequest(requestBody);

        UUID uuid = UUID.randomUUID();
        Instant hireDate = Instant.now();

        EmployeeRecord employee = new EmployeeRecord();
        employee.setUuid(uuid);
        employee.setFirstName(requestBody.getFirstName().trim());
        employee.setLastName(requestBody.getLastName().trim());
        employee.setFullName(employee.getFirstName() + " " + employee.getLastName());
        employee.setSalary(requestBody.getSalary());
        employee.setAge(requestBody.getAge());
        employee.setJobTitle(requestBody.getJobTitle().trim());
        employee.setEmail(requestBody.getEmail().trim());
        employee.setContractHireDate(hireDate);
        employee.setContractTerminationDate(null);

        employeeStore.put(uuid, employee);
        return employee;
    }

    private void validateCreateRequest(CreateEmployeeRequest requestBody) {
        if (requestBody == null) {
            throw new IllegalArgumentException("Request body is required.");
        }
        if (isBlank(requestBody.getFirstName())) {
            throw new IllegalArgumentException("First name is required.");
        }
        if (isBlank(requestBody.getLastName())) {
            throw new IllegalArgumentException("Last name is required.");
        }
        if (requestBody.getSalary() == null || requestBody.getSalary() <= 0) {
            throw new IllegalArgumentException("Salary must be greater than 0.");
        }
        if (requestBody.getAge() == null || requestBody.getAge() <= 0) {
            throw new IllegalArgumentException("Age must be greater than 0.");
        }
        if (isBlank(requestBody.getJobTitle())) {
            throw new IllegalArgumentException("Job title is required.");
        }
        if (isBlank(requestBody.getEmail())) {
            throw new IllegalArgumentException("Email is required.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private void seedSampleEmployee() {
        EmployeeRecord sample = new EmployeeRecord();
        UUID uuid = UUID.randomUUID();

        sample.setUuid(uuid);
        sample.setFirstName("Onkar");
        sample.setLastName("Birajdar");
        sample.setFullName("Onkar Birajdar");
        sample.setSalary(100000);
        sample.setAge(22);
        sample.setJobTitle("Associate Software Engineer");
        sample.setEmail("onkarbirajdar098@gmail.com");
        sample.setContractHireDate(Instant.now());
        sample.setContractTerminationDate(null);

        employeeStore.put(uuid, sample);
    }

    private static class EmployeeRecord implements Employee {
        private UUID uuid;
        private String firstName;
        private String lastName;
        private String fullName;
        private Integer salary;
        private Integer age;
        private String jobTitle;
        private String email;
        private Instant contractHireDate;
        private Instant contractTerminationDate;

        @Override
        public UUID getUuid() {
            return uuid;
        }

        @Override
        public void setUuid(UUID uuid) {
            this.uuid = uuid;
        }

        @Override
        public String getFirstName() {
            return firstName;
        }

        @Override
        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        @Override
        public String getLastName() {
            return lastName;
        }

        @Override
        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        @Override
        public String getFullName() {
            return fullName;
        }

        @Override
        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        @Override
        public Integer getSalary() {
            return salary;
        }

        @Override
        public void setSalary(Integer salary) {
            this.salary = salary;
        }

        @Override
        public Integer getAge() {
            return age;
        }

        @Override
        public void setAge(Integer age) {
            this.age = age;
        }

        @Override
        public String getJobTitle() {
            return jobTitle;
        }

        @Override
        public void setJobTitle(String jobTitle) {
            this.jobTitle = jobTitle;
        }

        @Override
        public String getEmail() {
            return email;
        }

        @Override
        public void setEmail(String email) {
            this.email = email;
        }

        @Override
        public Instant getContractHireDate() {
            return contractHireDate;
        }

        @Override
        public void setContractHireDate(Instant contractHireDate) {
            this.contractHireDate = contractHireDate;
        }

        @Override
        public Instant getContractTerminationDate() {
            return contractTerminationDate;
        }

        @Override
        public void setContractTerminationDate(Instant contractTerminationDate) {
            this.contractTerminationDate = contractTerminationDate;
        }
    }
}
