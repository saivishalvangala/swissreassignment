
package com.swissre.validation.api;

import java.util.List;

import org.swissre.model.Employee;

public interface HierarchyValidator {
	/**
	 * Validates if the reporting line from ceo is too long
	 * @param employees
	 * @return
	 */
    List<String> validate(List<Employee> employees);
}
