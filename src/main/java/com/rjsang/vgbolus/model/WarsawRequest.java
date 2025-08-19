package com.rjsang.vgbolus.model;

public class WarsawRequest {
    private double carbohydrateGrams;
    private double proteinGrams;
    private double fatGrams;

    public WarsawRequest() {}

    public WarsawRequest(double carbohydrateGrams, double proteinGrams, double fatGrams) {
        this.carbohydrateGrams = carbohydrateGrams;
        this.proteinGrams = proteinGrams;
        this.fatGrams = fatGrams;
    }

    public double getCarbohydrateGrams() {
        return carbohydrateGrams;
    }

    public void setCarbohydrateGrams(double carbohydrateGrams) {
        this.carbohydrateGrams = carbohydrateGrams;
    }

    public double getProteinGrams() {
        return proteinGrams;
    }

    public void setProteinGrams(double proteinGrams) {
        this.proteinGrams = proteinGrams;
    }

    public double getFatGrams() {
        return fatGrams;
    }

    public void setFatGrams(double fatGrams) {
        this.fatGrams = fatGrams;
    }
}