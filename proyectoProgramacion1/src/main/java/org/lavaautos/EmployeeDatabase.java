package org.lavaautos;

import java.util.HashMap;
import java.util.Map;

public class EmployeeDatabase {
    private final Map<Integer, EmployeeInfo> employees = new HashMap<>();

    public EmployeeDatabase() {
        employees.put(1, new EmployeeInfo(1, "Carlos Ruiz", "Attendant", 8.50));
        employees.put(2, new EmployeeInfo(2, "María Gómez", "Cashier", 9.00));
        employees.put(3, new EmployeeInfo(3, "Luis Fernández", "Manager", 12.00));
    }

    public EmployeeInfo getEmployee(int id) {
        return employees.get(id);
    }

    public Map<Integer, EmployeeInfo> getAllEmployees() {
        return employees;
    }

    public static class EmployeeInfo {
        public final int id;
        public final String name;
        public final String role;
        public final double hourlyRate;

        public EmployeeInfo(int id, String name, String role, double hourlyRate) {
            this.id = id;
            this.name = name;
            this.role = role;
            this.hourlyRate = hourlyRate;
        }
    }
}

