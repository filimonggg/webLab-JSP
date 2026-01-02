package com.example.lab;

import java.io.Serializable;
import java.time.LocalDate;


public class Data implements Serializable {
    private double x;
    private double y;
    private double r;
    private boolean inside;
    private long executionTime;
    private String serverTime;

    public Data(double x, double y, double r, boolean inside, long executionTime, String serverTime){
        this.x = x;
        this.y = y;
        this.r = r;
        this.inside = inside;
        this.executionTime = executionTime;
        this.serverTime = serverTime;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getR() {
        return r;
    }

    public boolean getInside() {
        return inside;
    }

    public long getExecutionTime() {
        return executionTime;
    }

    public String getServerTime() {
        return serverTime;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setR(double r) {
        this.r = r;
    }

    public void setInside(boolean inside) {
        this.inside = inside;
    }

    public void setExecutionTime(long executionTime) {
        this.executionTime = executionTime;
    }

    public void setServerTime(String serverTime) {
        this.serverTime = serverTime;
    }
}

