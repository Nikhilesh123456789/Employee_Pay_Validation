package com.bigcompany.org;

import java.math.BigDecimal;
public abstract class Violation {

    private final int employeeId;
    private final String employeeName;

    protected Violation(Employee employee) {
        this.employeeId = employee.getId();
        this.employeeName = employee.getFullName();
    }
    public int getEmployeeId() {
        return employeeId;
    }
    public String getEmployeeName() {
        return employeeName;
    }
    public abstract String formatMessage();
}