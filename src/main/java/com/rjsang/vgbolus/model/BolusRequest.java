package com.rjsang.vgbolus.model;

public class BolusRequest {
    private double carbohydrateGrams;
    private double fatGrams;
    private double proteinGrams;

    public BolusRequest() {}

    public BolusRequest(double carbohydrateGrams, double fatGrams, double proteinGrams) {
        this.carbohydrateGrams = carbohydrateGrams;
        this.fatGrams = fatGrams;
        this.proteinGrams = proteinGrams;
    }

    public double getCarbohydrateGrams() {
        return carbohydrateGrams;
    }

    public void setCarbohydrateGrams(double carbohydrateGrams) {
        this.carbohydrateGrams = carbohydrateGrams;
    }

    public double getFatGrams() {
        return fatGrams;
    }

    public void setFatGrams(double fatGrams) {
        this.fatGrams = fatGrams;
    }

    public double getProteinGrams() {
        return proteinGrams;
    }

    public void setProteinGrams(double proteinGrams) {
        this.proteinGrams = proteinGrams;
    }
}