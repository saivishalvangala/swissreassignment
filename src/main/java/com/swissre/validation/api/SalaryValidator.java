
package com.swissre.validation.api;

import java.util.List;

import org.swissre.model.Employee;

public interface SalaryValidator {
	/**
	 * Validates if any manager has less or equal salary than sub-ordinates
	 * @param employees
	 * @return
	 */
    List<String> validate(List<Employee> employees);
}
