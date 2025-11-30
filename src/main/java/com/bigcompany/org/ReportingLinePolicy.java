package com.bigcompany.org;

import java.util.ArrayList;
import java.util.List;

public class ReportingLinePolicy {

    private final int maxManagersBetween;

    public ReportingLinePolicy(int maxManagersBetween) {
        this.maxManagersBetween = maxManagersBetween;
    }

    public List<ReportingLineViolation> evaluate(Organization organization) {
        List<ReportingLineViolation> violations = new ArrayList<>();

        for (Employee e : organization.getEmployees()) {
            int managersBetween = organization.managersBetweenEmployeeAndCeo(e);
            if (managersBetween > maxManagersBetween) {
                violations.add(new ReportingLineViolation(
                        e,
                        managersBetween,
                        maxManagersBetween
                ));
            }
        }

        return violations;
    }
}
