package org.example.Data_Model;

import java.io.Serializable;

public class Employee implements Serializable {
    private int idEmployee;
    private String name;
    private static int idCounter = 0;
    private static final long serialVersionUID = 1L;


    public Employee() {}

    public Employee(String name) {
        this.idEmployee = idCounter++;
        this.name = name;
    }

    public static int getIdCounter() {
        return idCounter;
    }

    public static void setIdCounter(int idCounter) {
        Employee.idCounter = idCounter;
    }

    public int getIdEmployee() {
        return idEmployee;
    }

    public void setIdEmployee(int idEmployee) {
        this.idEmployee = idEmployee;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "idEmployee=" + idEmployee +
                ", name='" + name + '\'' +
                '}';
    }
}
