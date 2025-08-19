package com.rjsang.vgbolus.service;

import com.rjsang.vgbolus.model.BolusRequest;
import com.rjsang.vgbolus.model.BolusResponse;
import org.springframework.stereotype.Service;

@Service
public class BolusCalculationService {

    public BolusResponse calculateBolus(BolusRequest request) {
        double carbs = request.getCarbohydrateGrams();
        double fat = request.getFatGrams();
        double protein = request.getProteinGrams();
        
        double upfrontCarbs;
        double extendedCarbs;
        int extendDurationMinutes;
        
        // Method A: For meals with > 40g fat and > 25g protein
        if (fat > 40 && protein > 25) {
            // Increase calculated carbs by 30-35% (using 32.5% as midpoint)
            double adjustedCarbs = carbs * 1.325;
            
            // 50% as normal pre-meal bolus, 50% extended over 2-2.5 hours
            upfrontCarbs = adjustedCarbs * 0.5;
            extendedCarbs = adjustedCarbs * 0.5;
            extendDurationMinutes = 150; // 2.5 hours
        } else {
            // Regular bolus for meals not meeting Method A criteria
            upfrontCarbs = carbs;
            extendedCarbs = 0;
            extendDurationMinutes = 0;
        }
        
        upfrontCarbs = Math.round(upfrontCarbs * 10.0) / 10.0;
        extendedCarbs = Math.round(extendedCarbs * 10.0) / 10.0;
        
        return new BolusResponse(upfrontCarbs, extendedCarbs, extendDurationMinutes);
    }
}