package com.rjsang.vgbolus.controller;

import com.rjsang.vgbolus.model.WarsawRequest;
import com.rjsang.vgbolus.model.BolusResponse;
import com.rjsang.vgbolus.service.WarsawCalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/warsaw")
public class WarsawController {

    @Autowired
    private WarsawCalculationService warsawCalculationService;

    @PostMapping("/calculate")
    public BolusResponse calculateWarsaw(@RequestBody WarsawRequest request) {
        if (request.getCarbohydrateGrams() < 0 || request.getFatGrams() < 0 || request.getProteinGrams() < 0) {
            throw new IllegalArgumentException("Carbohydrate, fat, and protein grams must be non-negative");
        }
        return warsawCalculationService.calculateWarsaw(request);
    }
}