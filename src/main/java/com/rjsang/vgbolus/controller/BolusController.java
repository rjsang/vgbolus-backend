package com.rjsang.vgbolus.controller;

import com.rjsang.vgbolus.model.BolusRequest;
import com.rjsang.vgbolus.model.BolusResponse;
import com.rjsang.vgbolus.service.BolusCalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bolus")
public class BolusController {

    @Autowired
    private BolusCalculationService bolusCalculationService;

    @PostMapping("/calculate")
    public BolusResponse calculateBolus(@RequestBody BolusRequest request) {
        if (request.getCarbohydrateGrams() < 0 || request.getFatGrams() < 0 || request.getProteinGrams() < 0) {
            throw new IllegalArgumentException("Carbohydrate, fat, and protein grams must be non-negative");
        }
        return bolusCalculationService.calculateBolus(request);
    }
}