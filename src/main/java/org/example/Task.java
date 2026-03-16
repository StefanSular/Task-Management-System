package org.example;

sealed public abstract class Task permits SimpleTask, ComplexTask {
    private int idTask;
    private String statusTask;
    private static int idcnt=0;

    public abstract int estimateDuration();

    public Task(int idTask, String statusTask) {
        this.idTask = idcnt++;
        this.statusTask = statusTask;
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
}
