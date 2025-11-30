package com.bigcompany.org;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class ManagerSalaryPolicy {

    private final BigDecimal minMultiplier;
    private final BigDecimal maxMultiplier;

    public ManagerSalaryPolicy(double minMultiplier, double maxMultiplier) {
        this.minMultiplier = BigDecimal.valueOf(minMultiplier);
        this.maxMultiplier = BigDecimal.valueOf(maxMultiplier);
    }

    public List<SalaryViolation> evaluate(Organization organization) {
        List<SalaryViolation> violations = new ArrayList<>();

        for (Employee manager : organization.getEmployees()) {
            if (manager.getDirectReports().isEmpty()) {
                continue;
            }

            BigDecimal average = averageSalary(manager.getDirectReports());
            BigDecimal minAllowed = average.multiply(minMultiplier);
            BigDecimal maxAllowed = average.multiply(maxMultiplier);

            if (manager.getSalary().compareTo(minAllowed) < 0) {
                BigDecimal diff = minAllowed.subtract(manager.getSalary())
                                            .setScale(2, RoundingMode.HALF_UP);
                violations.add(new SalaryViolation(
                        manager,
                        SalaryViolation.Type.UNDERPAID,
                        manager.getSalary(),
                        minAllowed,
                        diff
                ));
            } else if (manager.getSalary().compareTo(maxAllowed) > 0) {
                BigDecimal diff = manager.getSalary().subtract(maxAllowed)
                                          .setScale(2, RoundingMode.HALF_UP);
                violations.add(new SalaryViolation(
                        manager,
                        SalaryViolation.Type.OVERPAID,
                        manager.getSalary(),
                        maxAllowed,
                        diff
                ));
            }
        }

        return violations;
    }

    private BigDecimal averageSalary(List<Employee> employees) {
        BigDecimal sum = BigDecimal.ZERO;
        for (Employee e : employees) {
            sum = sum.add(e.getSalary());
        }
        return sum.divide(BigDecimal.valueOf(employees.size()), 4, RoundingMode.HALF_UP);
    }
}
