package com.swissre.validation.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.swissre.model.Employee;

import com.swissre.validation.api.HierarchyValidator;

public class HierarchyValidatorImpl implements HierarchyValidator {

    private static final int MAX_DEPTH = 4;

    @Override
    public List<String> validate(List<Employee> employees) {
        List<String> hierarchyIssues = new ArrayList<>();

        // Build map for fast lookup
        Map<Integer, Employee> employeeMap = new HashMap<>();
        for (Employee e : employees) {
            employeeMap.put(e.getId(), e);
        }

        // Memoization: employeeId -> depth
        Map<Integer, Integer> dp = new HashMap<>();

        // Check each employee
        for (Employee e : employees) {
            int depth = getDepth(e, employeeMap, dp);

            if (depth > MAX_DEPTH) {
                hierarchyIssues.add("Employee " + e.getFirstName() + "." + e.getLastName()
                        + " has reporting line longer than allowed by "
                        + (depth - MAX_DEPTH) + " levels");
            }
        }

        return hierarchyIssues;
    }

    private int getDepth(Employee employee,
                         Map<Integer, Employee> employeeMap,
                         Map<Integer, Integer> dp
                        ) {

        // Return cached depth if already computed
        if (dp.containsKey(employee.getId())) {
            return dp.get(employee.getId());
        }

        Integer managerId = employee.getManagerId();
        int depth = 0;

        if (managerId != null) {
            Employee manager = employeeMap.get(managerId);
            if (manager != null) {
                depth = 1 + getDepth(manager, employeeMap, dp);
            }
        }

        

        // Cache result
        dp.put(employee.getId(), depth);
        return depth;
    }
}

