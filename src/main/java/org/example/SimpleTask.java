package org.example;

public final class SimpleTask extends Task{
    private int startHour;
    private int endHour;


    public int estimateDuration(){
        return endHour - startHour;
    }


    public SimpleTask(int idTask, String statusTask, int endHour, int startHour) {
        super(idTask, statusTask);
        this.endHour = endHour;
        this.startHour = startHour;
    }

    public int getStartHour() {
        return startHour;
    }

    public void setStartHour(int startHour) {
        this.startHour = startHour;
    }

    public int getEndHour() {
        return endHour;
    }

    public void setEndHour(int endHour) {
        this.endHour = endHour;
    }
}
