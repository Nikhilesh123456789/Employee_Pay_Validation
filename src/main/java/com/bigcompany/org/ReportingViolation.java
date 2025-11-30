package com.bigcompany.org;

public class ReportingLineViolation extends Violation {

    private final int managersBetween;
    private final int limit;

    public ReportingLineViolation(Employee employee,
                                  int managersBetween,
                                  int limit) {
        super(employee);
        this.managersBetween = managersBetween;
        this.limit = limit;
    }

    @Override
    public String formatMessage() {
        int extra = managersBetween - limit;
        return String.format(
            "Employee %s (id=%d) has %d managers between them and CEO (too long by %d)",
            getEmployeeName(), getEmployeeId(), managersBetween, extra
        );
    }
}
