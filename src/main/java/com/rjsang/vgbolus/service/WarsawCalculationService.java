package com.rjsang.vgbolus.service;

import com.rjsang.vgbolus.model.WarsawRequest;
import com.rjsang.vgbolus.model.BolusResponse;
import org.springframework.stereotype.Service;

@Service
public class WarsawCalculationService {

    public BolusResponse calculateWarsaw(WarsawRequest request) {
        double carbs = request.getCarbohydrateGrams();
        double protein = request.getProteinGrams();
        double fat = request.getFatGrams();
        
        // Warsaw Method (Method B):
        // 1. Calculate normal carb bolus using ICR (we return carbs as upfront)
        double upfrontCarbs = carbs;
        
        // 2. Calculate protein/fat bolus:
        // Total calories from protein/fat ÷ 10 = carb equivalent
        double proteinCalories = protein * 4; // 1g protein = 4 kcal
        double fatCalories = fat * 9; // 1g fat = 9 kcal
        double totalProteinFatCalories = proteinCalories + fatCalories;
        double extendedCarbs = totalProteinFatCalories / 10;
        
        // 3. Determine extended bolus duration based on carb equivalent:
        int extendDurationMinutes;
        if (extendedCarbs <= 10) {
            extendDurationMinutes = 180; // 3 hours
        } else if (extendedCarbs <= 20) {
            extendDurationMinutes = 240; // 4 hours
        } else if (extendedCarbs <= 30) {
            extendDurationMinutes = 300; // 5 hours
        } else {
            extendDurationMinutes = 480; // 8 hours
        }
        
        // Round to one decimal place
        upfrontCarbs = Math.round(upfrontCarbs * 10.0) / 10.0;
        extendedCarbs = Math.round(extendedCarbs * 10.0) / 10.0;
        
        return new BolusResponse(upfrontCarbs, extendedCarbs, extendDurationMinutes);
    }
}