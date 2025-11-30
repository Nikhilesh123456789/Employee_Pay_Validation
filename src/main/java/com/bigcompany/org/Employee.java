package com.bigcompany.org;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Employee {

    private final int id;
    private final String firstName;
    private final String lastName;
    private final BigDecimal salary;
    private final Integer managerId;
    private Employee manager;
    private final List<Employee> directReports = new ArrayList<>();
    public Employee(int id, String firstName, String lastName,
                    BigDecimal salary, Integer managerId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.managerId = managerId;
    }
    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public BigDecimal getSalary() { return salary; }
    public Integer getManagerId() { return managerId; }
    public Employee getManager() { return manager; }
    public void setManager(Employee manager) { this.manager = manager; }
    public List<Employee> getDirectReports() { return directReports; }
    public void addDirectReport(Employee e) {
        directReports.add(e);
    }
    public String getFullName() {
        return firstName + " " + lastName;
    }
    @Override
    public String toString() {
        return id + " - " + getFullName();
    }
}