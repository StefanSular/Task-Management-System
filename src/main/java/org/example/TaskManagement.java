package org.example;

import java.util.List;
import java.util.Map;

public class TaskManagement {
    private Map<Employee, List<Task>> map;


    public void assignTaskToEmployee(int idEmployee, Task task){
        for(Map.Entry<Employee, List<Task>> e: map.entrySet()){
            if(e.getKey().getIdEmployee()==idEmployee){
                e.getValue().add(task);
            }
        }

    }

    public int calculateEmployeeWorkDuration(int idEmployee){
        int duration = 0;
        for(Map.Entry<Employee, List<Task>> e: map.entrySet()){
            if(e.getKey().getIdEmployee()==idEmployee){
                for(Task t : e.getValue()){
                    if(t.getStatusTask().equalsIgnoreCase("Completed")){
                        duration += t.estimateDuration();
                    }
                }
            }
        }
        return duration;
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


}
