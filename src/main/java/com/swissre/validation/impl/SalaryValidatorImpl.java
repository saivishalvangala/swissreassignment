
package com.swissre.validation.impl;

import com.swissre.validation.api.SalaryValidator;

import java.util.ArrayList;
import java.util.List;

import org.swissre.model.Employee;

public class SalaryValidatorImpl implements SalaryValidator {
    @Override
    public List<String> validate(List<Employee> employees) {
    	List<String> salaryValidationIssues = new ArrayList<>();

        for (Employee manager : employees) {
            List<Employee> subs = manager.getSubordinates();

            if (subs == null || subs.isEmpty()) {
                continue; // skip managers with no subordinates
            }

            // Calculate average salary of direct subordinates
            double avgSubSalary = subs.stream()
                                      .mapToDouble(Employee::getSalary)
                                      .average()
                                      .orElse(0.0);

            double minAllowed = avgSubSalary * 1.2;  // 20% more
            double maxAllowed = avgSubSalary * 1.5;  // 50% more
            double managerSalary = manager.getSalary();

            if (managerSalary < minAllowed) {
                double shortfall = minAllowed - managerSalary;
                salaryValidationIssues.add("Manager " + manager.getFirstName() + "." + manager.getLastName() +
                           " earns LESS than allowed minimum by " +
                           String.format("%.2f", shortfall));
            } else if (managerSalary > maxAllowed) {
                double excess = managerSalary - maxAllowed;
                salaryValidationIssues.add("Manager " + manager.getFirstName() + "." + manager.getLastName()+
                           " earns MORE than allowed maximum by " +
                           String.format("%.2f", excess));
            }
        }

        return salaryValidationIssues;
    }
}
