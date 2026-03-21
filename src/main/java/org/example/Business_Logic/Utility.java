package org.example.Business_Logic;

import org.example.Data_Model.Employee;
import org.example.Data_Model.Task;

import java.util.*;

public class Utility {
    public static List<Employee> displayEmployeeGraterWorkDuration40(Map<Employee, List<Task>> map, TaskManagement t){
         List<Employee> filter = new ArrayList<>();
         Map<Employee, Integer> auxmap= new HashMap<>();

         for(Map.Entry<Employee, List<Task>> entry : map.entrySet()){
             int time =t.calculateEmployeeWorkDuration(entry.getKey().getIdEmployee());
             if(time >=40){
                 filter.add(entry.getKey());
                 auxmap.put(entry.getKey(),time);
             }
         }

         Collections.sort(filter, new Comparator<Employee>() {
             public int compare(Employee e1, Employee e2) {
//                 int t1 = t.calculateEmployeeWorkDuration(e1.getIdEmployee());
//                 int t2 = t.calculateEmployeeWorkDuration(e2.getIdEmployee());
                 int t1 = auxmap.get(e1);
                 int t2 = auxmap.get(e2);
                 return Integer.compare(t1,t2);
             }
         });

         return filter;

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
