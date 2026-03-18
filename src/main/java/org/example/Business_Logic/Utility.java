package org.example.Business_Logic;

import org.example.Data_Model.Employee;
import org.example.Data_Model.Task;

import java.util.*;

public class Utility {
    public static void displayEmployeeGraterWorkDuration40(Map<Employee, List<Task>> map, TaskManagement t){
         List<Employee> filter = new ArrayList<>();

         for(Map.Entry<Employee, List<Task>> entry : map.entrySet()){
             if(t.calculateEmployeeWorkDuration(entry.getKey().getIdEmployee()) >=40){
                 filter.add(entry.getKey());
             }
         }

         Collections.sort(filter, new Comparator<Employee>() {
             public int compare(Employee e1, Employee e2) {
                 int t1 = t.calculateEmployeeWorkDuration(e1.getIdEmployee());
                 int t2 = t.calculateEmployeeWorkDuration(e2.getIdEmployee());
                 return Integer.compare(t1,t2);
             }
         });

         for(Employee e: filter){
             System.out.println(e);
         }


    }

    public static Map<String, Map<String, Integer>> computeTask(Map<Employee, List<Task>> map, TaskManagement t){
        Map<String, Map<String, Integer>> rez = new HashMap<>();
        for(Map.Entry<Employee, List<Task>> entry : map.entrySet()){
            int completed =0;
            int uncompleted =0;
            for(Task task: entry.getValue()){
                if(task.getStatusTask().equalsIgnoreCase("Completed")){
                    completed++;
                }
                else uncompleted++;
            }
            Map<String, Integer> status = new HashMap<>();
            status.put("Completed",completed);
            status.put("Uncompleted",uncompleted);
            rez.put(entry.getKey().getName(), status);
        }
        return rez;
    }



}
