package org.example;

import org.example.Business_Logic.TaskManagement;
import org.example.Data_Model.Employee;
import org.example.Data_Model.SimpleTask;
import org.example.Data_Model.Task;
import org.example.GUI.GUI;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        TaskManagement tm = new TaskManagement();

        Employee e1 = new Employee("Stefan");
        Employee e2 = new Employee("Luv");

        List<Task> tasks1 = new ArrayList<>();
        tasks1.add(new SimpleTask("Completed", 10, 8));
        tasks1.add(new SimpleTask("Completed", 14, 10));
        tasks1.add(new SimpleTask("Uncompleted", 18, 15));
        tm.getMap().put(e1, tasks1);

        List<Task> tasks2 = new ArrayList<>();
        tasks2.add(new SimpleTask("Completed", 12, 8));
        tasks2.add(new SimpleTask("Uncompleted", 16, 12));
        tasks2.add(new SimpleTask("Completed", 20, 16));
        tm.getMap().put(e2, tasks2);




        new GUI(tm);





    }
}