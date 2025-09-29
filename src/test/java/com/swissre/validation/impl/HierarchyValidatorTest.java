
package com.swissre.validation.impl;

import org.junit.jupiter.api.Test;
import org.swissre.model.Employee;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class HierarchyValidatorTest {

	 @Test
	    void testReportingLineTooLong() {
	        Employee ceo = new Employee(1, "Jean", "u", 500, null);
	        Employee m1 = new Employee(2, "Samir", "b", 400, 1);
	        Employee m2 = new Employee(3, "Geetha", "b", 300, 2);
	        Employee m3 = new Employee(4, "Priya", "k", 250, 3);
	        Employee m4 = new Employee(5, "Shakthi", "y", 200, 4);
	        Employee emp = new Employee(6, "Preeti", "m", 100, 5); // depth = 5

	        HierarchyValidatorImpl validator = new HierarchyValidatorImpl();
	        List<String> results = validator.validate(List.of(ceo, m1, m2, m3, m4, emp));
	        assertTrue(results.get(0).equals("Employee Preeti.m has reporting line longer than allowed by 1 levels"));
	    }

	    @Test
	    void testValidHierarchy() {
	        Employee ceo = new Employee(1, "Jean", "u", 500, null);
	        Employee m1 = new Employee(2, "Samir", "k", 400, 1);
	        Employee m2 = new Employee(3, "Geetha", "j", 300, 2);
	        Employee emp = new Employee(4, "Shakthi", "m", 100, 3); // depth = 3 (valid)

	        HierarchyValidatorImpl validator = new HierarchyValidatorImpl();
	        List<String> results = validator.validate(List.of(ceo, m1, m2, emp));

	        assertTrue(results.isEmpty());
	    }
}
