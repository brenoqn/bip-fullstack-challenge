package com.example.backend.service;

import com.example.backend.dto.TransferRequest;
import com.example.ejb.BeneficioEjbService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BeneficioTransferService {

    private final BeneficioEjbService beneficioEjbService;

    public BeneficioTransferService(BeneficioEjbService beneficioEjbService) {
        this.beneficioEjbService = beneficioEjbService;
    }

    @Transactional
    public void transfer(TransferRequest request) {
        beneficioEjbService.transfer(request.getFromId(), request.getToId(), request.getAmount());
    }
}
