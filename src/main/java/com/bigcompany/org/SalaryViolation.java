package com.bigcompany.org;

import java.math.BigDecimal;

public class SalaryViolation extends Violation {

    public enum Type { UNDERPAID, OVERPAID }

    private final Type type;
    private final BigDecimal actualSalary;
    private final BigDecimal thresholdSalary;
    private final BigDecimal difference;

    public SalaryViolation(Employee employee,
                           Type type,
                           BigDecimal actualSalary,
                           BigDecimal thresholdSalary,
                           BigDecimal difference) {
        super(employee);
        this.type = type;
        this.actualSalary = actualSalary;
        this.thresholdSalary = thresholdSalary;
        this.difference = difference;
    }

    @Override
    public String formatMessage() {
        String relation = (type == Type.UNDERPAID) ? "at least" : "no more than";
        String desc = (type == Type.UNDERPAID) ? "short by" : "excess by";
        return String.format(
            "Manager %s (id=%d) earns %s, should earn %s %s ( %s %s )",
            getEmployeeName(),
            getEmployeeId(),
            formatMoney(actualSalary),
            relation,
            formatMoney(thresholdSalary),
            desc,
            formatMoney(difference)
        );
    }
    private static String formatMoney(BigDecimal amount) {
        return amount.setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
    }
}
