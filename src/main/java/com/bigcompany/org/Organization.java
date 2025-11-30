package com.bigcompany.org;

import java.util.*;
public class Organization {

    private final Map<Integer, Employee> employeesById;
    private final Employee ceo;
    private final Map<Integer, Integer> depthFromCeo;

    Organization(Map<Integer, Employee> employeesById,
                 Employee ceo,
                 Map<Integer, Integer> depthFromCeo) {
        this.employeesById = Map.copyOf(employeesById);
        this.ceo = ceo;
        this.depthFromCeo = Map.copyOf(depthFromCeo);
    }

    public Collection<Employee> getEmployees() {
        return employeesById.values();
    }

    public Employee getCeo() {
        return ceo;
    }

    public Optional<Employee> findById(int id) {
        return Optional.ofNullable(employeesById.get(id));
    }

    public int managersBetweenEmployeeAndCeo(Employee e) {
        Integer depth = depthFromCeo.get(e.getId());
        if (depth == null || depth <= 1) {
            return 0;
        }
        return depth - 1;
    }
}
