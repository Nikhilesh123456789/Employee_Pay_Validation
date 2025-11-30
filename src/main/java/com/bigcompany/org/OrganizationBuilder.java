package com.bigcompany.org;

import java.util.*;
public final class OrganizationBuilder {

    private OrganizationBuilder() {}

    public static Organization build(Collection<Employee> employees) {
        Map<Integer, Employee> byId = new HashMap<>();
        employees.forEach(e -> byId.put(e.getId(), e));
        Employee ceo = null;
        for (Employee e : byId.values()) {
            if (e.getManagerId() == null) {
                ceo = e;
            } else {
                Employee manager = byId.get(e.getManagerId());
                if (manager == null) {
                    throw new IllegalStateException(
                            "Missing manager with id " + e.getManagerId() + " for employee " + e);
                }
                e.setManager(manager);
                manager.addDirectReport(e);
            }
        }
        if (ceo == null) {
            throw new IllegalStateException("No CEO (employee without managerId) found");
        }
        Map<Integer, Integer> depth = new HashMap<>();
        Queue<Employee> queue = new ArrayDeque<>();
        depth.put(ceo.getId(), 0);
        queue.add(ceo);
        while (!queue.isEmpty()) {
            Employee current = queue.poll();
            int currentDepth = depth.get(current.getId());
            for (Employee child : current.getDirectReports()) {
                depth.put(child.getId(), currentDepth + 1);
                queue.add(child);
            }
        }
        return new Organization(byId, ceo, depth);
    }
}