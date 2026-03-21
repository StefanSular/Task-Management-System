package org.example.Data_Model;

public class Employee {
    private int idEmployee;
    private String name;
    private static int idCounter = 0;


    public Employee() {}

    public Employee(String name) {
        this.idEmployee = idCounter++;
        this.name = name;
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
