
package com.swissre.validation.impl;

import org.junit.jupiter.api.Test;
import org.swissre.model.Employee;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SalaryValidatorTest {
	@Test
    void testManagerWithinAllowedRange() {
        // Subordinate salary = 100
        Employee manager = new Employee(1, "Samir", "Boss", 130, null); // avgSubSalary=100 → allowed: 120–150
        Employee sub = new Employee(2, "Geetha", "Worker", 100, 1);

        manager.getSubordinates().add(sub);

        SalaryValidatorImpl validator = new SalaryValidatorImpl();
        List<String> results = validator.validate(List.of(manager, sub));

        assertTrue(results.isEmpty(), "Manager should be within allowed salary range.");
    }

    @Test
    void testManagerLowerThanAllowed() {
        // Subordinate salary = 200 → avg = 200 → allowed range = 240–300
        Employee manager = new Employee(1, "Samir", "m", 220, null);
        Employee sub = new Employee(2, "Geetha", "p", 200, 1);

        manager.getSubordinates().add(sub);

        SalaryValidatorImpl validator = new SalaryValidatorImpl();
        List<String> results = validator.validate(List.of(manager, sub));

        assertTrue(results.get(0).equals("Manager Samir.m earns LESS than allowed minimum by 20.00"));
    }

    @Test
    void testManagerHigherThanAllowed() {
        // Subordinate salary = 100 → avg = 100 → allowed range = 120–150
        Employee manager = new Employee(1, "Samir", "b", 200, null);
        Employee sub = new Employee(2, "Geetha", "p", 100, 1);

        manager.getSubordinates().add(sub);

        SalaryValidatorImpl validator = new SalaryValidatorImpl();
        List<String> results = validator.validate(List.of(manager, sub));

        assertTrue(results.get(0).equals("Manager Samir.b earns MORE than allowed maximum by 50.00"));
    }
}
