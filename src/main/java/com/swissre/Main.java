
package com.swissre;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import org.swissre.model.Employee;

import com.swissre.builder.OrganizationBuilder;
import com.swissre.builder.impl.OrganizationBuilderImpl;
import com.swissre.validation.impl.HierarchyValidatorImpl;
import com.swissre.validation.impl.SalaryValidatorImpl;

public class Main {
    public static void main(String[] args) throws Exception {
        List<Employee> employees = new ArrayList<>();
        //read employee info from csv
        List<String> lines = Files.readAllLines(Paths.get("src/main/resources/employees.csv"));
        for (String line : lines) {
            String[] parts = line.split(",");
            int id = Integer.parseInt(parts[0]);
            String firstName = parts[1];
            String lastName = parts[2];
            int salary = Integer.parseInt(parts[3]);
            Integer managerId = parts[4].equals("null") ? null : Integer.parseInt(parts[4]);
            employees.add(new Employee(id, firstName, lastName, salary, managerId));
        }
        OrganizationBuilder orgBuilder = new OrganizationBuilderImpl();
        //build org info. Set each employee with the sub-ordinate list
        List<Employee> orgEmployees = orgBuilder.buildOrganization(employees);

        SalaryValidatorImpl salaryValidator = new SalaryValidatorImpl();
        HierarchyValidatorImpl hierarchyValidator = new HierarchyValidatorImpl();
        
        //validate Salary
        List<String> salaryErrors = salaryValidator.validate(orgEmployees);

        //Validate Hierarchy
        List<String> hierarchyErrors = hierarchyValidator.validate(orgEmployees);

        System.out.println("Total Salary Validation issues reported: "+salaryErrors.size());
        for(int i=0;i<salaryErrors.size();i++) {
        	System.out.println(i+1+") "+salaryErrors.get(i));
        }
        System.out.println();
        System.out.println("Total Hierarchy Validation issues reported: " + hierarchyErrors.size());
        for(int i=0;i<hierarchyErrors.size();i++) {
        	System.out.println(i+1+") "+hierarchyErrors.get(i));
        }

    }
}
