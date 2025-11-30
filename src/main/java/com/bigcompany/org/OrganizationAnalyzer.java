package com.bigcompany.org;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class OrganizationAnalyzer {

    private final Organization organization;
    private final ManagerSalaryPolicy salaryPolicy;
    private final ReportingLinePolicy reportingLinePolicy;

    public OrganizationAnalyzer(Collection<Employee> employees) {
        this.organization = OrganizationBuilder.build(employees);
        this.salaryPolicy = new ManagerSalaryPolicy(1.2, 1.5);
        this.reportingLinePolicy = new ReportingLinePolicy(4);
    }

    public List<String> findUnderpaidManagers() {
        return salaryPolicy.evaluate(organization).stream()
                .filter(v -> v.formatMessage().contains("short by"))
                .map(SalaryViolation::formatMessage)
                .collect(Collectors.toList());
    }

    public List<String> findOverpaidManagers() {
        return salaryPolicy.evaluate(organization).stream()
                .filter(v -> v.formatMessage().contains("excess by"))
                .map(SalaryViolation::formatMessage)
                .collect(Collectors.toList());
    }

    public List<String> findEmployeesWithTooLongChain() {
        return reportingLinePolicy.evaluate(organization).stream()
                .map(ReportingLineViolation::formatMessage)
                .collect(Collectors.toList());
    }
}
