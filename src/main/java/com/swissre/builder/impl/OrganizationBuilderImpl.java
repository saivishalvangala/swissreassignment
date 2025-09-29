package com.swissre.builder.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.swissre.model.Employee;

import com.swissre.builder.OrganizationBuilder;

public class OrganizationBuilderImpl implements OrganizationBuilder {

    @Override
    public List<Employee> buildOrganization(List<Employee> employees) {
        Map<Integer, Employee> employeeMap = new HashMap<>();
        for (Employee e : employees) {
            employeeMap.put(e.getId(), e);
        }
        for (Employee e : employees) {
            if (e.getManagerId() != null) {
                Employee manager = employeeMap.get(e.getManagerId());
                if (manager != null) {
                    manager.getSubordinates().add(e);
                }
            }
        }
        return new ArrayList<>(employeeMap.values());
    }
}
