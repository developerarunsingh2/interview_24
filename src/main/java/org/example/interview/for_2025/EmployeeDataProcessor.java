package org.example.interview.for_2025;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/*
Task: Process a list of `Department` objects to produce a single, alphabetized list of the names
of all employees who earn over a certain salary threshold. The names in the final list should be
in the format "Department Name: Employee Name".

Please also handle Null Safety: Departments or their employee lists might be null.
*/

public class EmployeeDataProcessor {

    static class Employee {
        private String name;
        private double salary;

        public Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        public String getName() {
            return name;
        }

        public double getSalary() {
            return salary;
        }
    }

    static class Department {
        private String name;
        private List<Employee> employees;

        public Department(String name, List<Employee> employees) {
            this.name = name;
            this.employees = employees;
        }

        public String getName() {
            return name;
        }

        public List<Employee> getEmployees() {
            return employees;
        }
    }

    public List<String> findHighEarners(List<Department> departments, double salaryThreshold) {
        if (departments == null) {
            return List.of();
        }

        return departments.stream()
                .filter(Objects::nonNull)                      // Skip null departments
                .flatMap(dept -> {
                    List<Employee> employees = dept.getEmployees();
                    if (employees == null) return Stream.empty();
                    return employees.stream()
                            .filter(Objects::nonNull)
                            .filter(emp -> emp.getSalary() > salaryThreshold)
                            .map(emp -> dept.getName() + ": " + emp.getName());
                })
                .sorted()
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        EmployeeDataProcessor processor = new EmployeeDataProcessor();

        List<Department> edgeCaseDepartments = Arrays.asList(
                new Department("Engineering", Arrays.asList(
                        new Employee("Alice", 110000),
                        null,
                        new Employee("Bob", 95000)
                )),
                new Department("HR", null),
                new Department("", Arrays.asList()),
                null,
                new Department("Finance", Arrays.asList(
                        new Employee("Liz", 150000),
                        new Employee("Charlie", -50000)
                ))
        );

        List<String> result2 = processor.findHighEarners(edgeCaseDepartments, 10000);
        System.out.println("Expected: " + result2);
        // Expected: [Engineering: Alice, Finance: Liz]
    }
}
