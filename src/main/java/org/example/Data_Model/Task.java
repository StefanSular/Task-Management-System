package org.example.Data_Model;

import java.io.Serializable;

sealed public abstract class Task implements Serializable permits SimpleTask, ComplexTask {
    private int idTask;
    private String statusTask;
    private static int idcnt=0;
    private static final long serialVersionUID = 1L;

    public abstract int estimateDuration();

    public Task(String statusTask) {
        this.idTask = idcnt++;
        this.statusTask = statusTask;
    }

    public static int getIdcnt() {
        return idcnt;
    }

    public static void setIdcnt(int idcnt) {
        Task.idcnt = idcnt;
    }

    public int getIdTask() {
        return idTask;
    }

    public void setIdTask(int idTask) {
        this.idTask = idTask;
    }

    public String getStatusTask() {
        return statusTask;
    }

    public void setStatusTask(String statusTask) {
        this.statusTask = statusTask;
    }

    @Override
    public String toString() {
        return "Task{" +
                "idTask=" + idTask +
                ", statusTask='" + statusTask + '\'' +
                '}';
    }
}
