
package com.bigcompany.org;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: java -jar org-analyzer.jar <employees.csv>");
            System.exit(1);
        }
        Path path = Path.of(args[0]);
        List<Employee> employees = readEmployees(path);
        OrganizationAnalyzer analyzer = new OrganizationAnalyzer(employees);
        System.out.println("----- Underpaid managers -----");
        analyzer.findUnderpaidManagers().forEach(System.out::println);
        System.out.println("\n--- Overpaid managers ----");
        analyzer.findOverpaidManagers().forEach(System.out::println);
        System.out.println("\n---- Employees with too long reporting line ----");
        analyzer.findEmployeesWithTooLongChain().forEach(System.out::println);
    }

    private static List<Employee> readEmployees(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        List<Employee> employees = new ArrayList<>();
        if (lines.isEmpty()) {
            return employees;
        }
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split("\\s*,\\s*");
            if (parts.length < 4) {
                throw new IllegalArgumentException("Invalid CSV line: " + line);
            }
            int id = Integer.parseInt(parts[0]);
            String firstName = parts[1];
            String lastName = parts[2];
            BigDecimal salary = new BigDecimal(parts[3]);
            Integer managerId = null;
            if (parts.length >= 5 && !parts[4].isBlank()) {
                managerId = Integer.valueOf(parts[4]);
            }
            employees.add(new Employee(id, firstName, lastName, salary, managerId));
        }
        return employees;
    }
}
