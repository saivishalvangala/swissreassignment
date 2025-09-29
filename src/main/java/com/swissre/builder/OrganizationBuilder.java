package com.swissre.builder;

import java.util.List;

import org.swissre.model.Employee;

public interface OrganizationBuilder {
	/**
	 * Builds Employees along with their sub-ordinate details
	 * @param employees
	 * @return
	 */
	List<Employee> buildOrganization(List<Employee> employees);
}
