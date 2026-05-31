package com.undoschool.scheduler.service;

import com.undoschool.scheduler.model.Offering;
import com.undoschool.scheduler.repository.OfferingRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OfferingService {

    @Autowired
    private OfferingRepository offeringRepository;

    public Offering createOffering(Offering offering) {
        return offeringRepository.save(offering);
    }

    public List<Offering> getAllOfferings() {
        return offeringRepository.findAll();
    }
}