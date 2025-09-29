
package com.swissre.builder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.swissre.model.Employee;

import com.swissre.builder.impl.OrganizationBuilderImpl;

public class OrganizationBuilderTest {
	 @Test
	    void testBuildOrganization() {
	        Employee manager = new Employee(1, "John", "Doe", 200, null);
	        Employee sub1 = new Employee(2, "Jane", "Smith", 150, 1);
	        Employee sub2 = new Employee(3, "Bob", "Brown", 100, 1);

	        List<Employee> employees = Arrays.asList(manager, sub1, sub2);

	        OrganizationBuilder builder = new OrganizationBuilderImpl();
	        builder.buildOrganization(employees);

	        
	        assertEquals(2, manager.getSubordinates().size(), "Manager should have 2 subordinates");
	        assertTrue(manager.getSubordinates().contains(sub1));
	        assertTrue(manager.getSubordinates().contains(sub2));
	        
	        assertTrue(sub1.getSubordinates().isEmpty());
	        assertTrue(sub2.getSubordinates().isEmpty());
	    }
}
