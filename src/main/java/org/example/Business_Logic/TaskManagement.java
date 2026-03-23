package org.example.Business_Logic;

import org.example.Data_Model.ComplexTask;
import org.example.Data_Model.Employee;
import org.example.Data_Model.SimpleTask;
import org.example.Data_Model.Task;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskManagement {
    private Map<Employee, List<Task>> map;

    public TaskManagement() {
        this.map = new HashMap<Employee, List<Task>>();
    }


    public void assignTaskToEmployee(int idEmployee, Task task){
        for(Map.Entry<Employee, List<Task>> e: map.entrySet()){
            if(e.getKey().getIdEmployee()==idEmployee){
                if(e.getValue() != null){
                    e.getValue().add(task);
                    return;

                }
            }
        }

    }

    public int calculateEmployeeWorkDuration(int idEmployee){
        int duration = 0;
        for(Map.Entry<Employee, List<Task>> e: map.entrySet()){
            if(e.getKey().getIdEmployee()==idEmployee){
                for(Task t : e.getValue()){
//                    if(t.getStatusTask().equalsIgnoreCase("Completed")){
//                        duration += t.estimateDuration();
//                    }
                    duration += calculateDurationRecursiv(t);
                }
                return duration;

            }
        }
        return duration;
    }

    private int calculateDurationRecursiv(Task t) {
        if (t instanceof SimpleTask) {
            if (t.getStatusTask().equalsIgnoreCase("Completed")) {
                return t.estimateDuration();
            }
            return 0;
        } else if (t instanceof ComplexTask complex) {
            int duration = 0;
            for (Task sub : complex.getTasks()) {
                duration += calculateDurationRecursiv(sub);
            }
            return duration;
        }
        return 0;
    }

    public void modifyTaskStatus(int idEmployee, int idTask){
        for(Map.Entry<Employee, List<Task>> e: map.entrySet()){
            if(e.getKey().getIdEmployee()==idEmployee){
                for(Task t : e.getValue()){
                    if(t.getIdTask() ==  idTask){
                        if(t.getStatusTask().equalsIgnoreCase("Completed")){
                            t.setStatusTask("Uncompleted");
                        }
                        else{
                            t.setStatusTask("Completed");
                        }
                    }
                }
            }
        }

    }

    public Map<Employee, List<Task>> getMap() {
        return map;
    }

    public void setMap(Map<Employee, List<Task>> map) {
        this.map = map;
    }
}
