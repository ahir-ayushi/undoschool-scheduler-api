package com.undoschool.scheduler.controller;

import com.undoschool.scheduler.model.Offering;
import com.undoschool.scheduler.service.OfferingService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/offerings")
public class OfferingController {

    @Autowired
    private OfferingService offeringService;

    @PostMapping
    public Offering createOffering(@RequestBody Offering offering) {
        return offeringService.createOffering(offering);
    }

    @GetMapping
    public List<Offering> getAllOfferings() {
        return offeringService.getAllOfferings();
    }
}