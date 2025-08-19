package com.rjsang.vgbolus.model;

public class BolusResponse {
    private double upfrontCarbs;
    private double extendedCarbs;
    private int extendDurationMinutes;

    public BolusResponse() {}

    public BolusResponse(double upfrontCarbs, double extendedCarbs, int extendDurationMinutes) {
        this.upfrontCarbs = upfrontCarbs;
        this.extendedCarbs = extendedCarbs;
        this.extendDurationMinutes = extendDurationMinutes;
    }

    public double getUpfrontCarbs() {
        return upfrontCarbs;
    }

    public void setUpfrontCarbs(double upfrontCarbs) {
        this.upfrontCarbs = upfrontCarbs;
    }

    public double getExtendedCarbs() {
        return extendedCarbs;
    }

    public void setExtendedCarbs(double extendedCarbs) {
        this.extendedCarbs = extendedCarbs;
    }

    public int getExtendDurationMinutes() {
        return extendDurationMinutes;
    }

    public void setExtendDurationMinutes(int extendDurationMinutes) {
        this.extendDurationMinutes = extendDurationMinutes;
    }
}