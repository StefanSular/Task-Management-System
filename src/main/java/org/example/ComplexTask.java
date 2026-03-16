package org.example;

import java.util.ArrayList;
import java.util.List;

public final class ComplexTask extends Task{
    private List<Task> tasks;


    @Override
    public int estimateDuration() {
        int duration = 0;
        for(Task t:tasks){
            duration += t.estimateDuration();
        }
        return duration;
    }

    public void addTask(Task task){
        tasks.add(task);
    }

    public void removeTask(Task task){
        tasks.remove(task);
    }

    public ComplexTask(int idTask, String statusTask, List<Task> tasks) {
        super(idTask, statusTask);
        this.tasks = new ArrayList<>(tasks);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }
}
