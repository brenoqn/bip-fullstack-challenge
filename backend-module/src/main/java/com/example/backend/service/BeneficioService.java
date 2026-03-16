package com.example.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.repository.BeneficioRepository;
import com.example.ejb.Beneficio;
import com.example.ejb.exception.BeneficioNotFoundException;

@Service
public class BeneficioService {

    private final BeneficioRepository beneficioRepository;

    public BeneficioService(BeneficioRepository beneficioRepository) {
        this.beneficioRepository = beneficioRepository;
    }

    @Transactional(readOnly = true)
    public List<Beneficio> list() {
        return beneficioRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Beneficio getById(Long id) {
        return beneficioRepository.findById(id)
                .orElseThrow(() -> new BeneficioNotFoundException("Benefício não encontrado"));
    }

    @Transactional
    public Beneficio create(Beneficio beneficio) {
        beneficio.setId(null);
        return beneficioRepository.save(beneficio);
    }

    @Transactional
    public Beneficio update(Long id, Beneficio payload) {
        Beneficio existing = getById(id);
        existing.setNome(payload.getNome());
        existing.setDescricao(payload.getDescricao());
        existing.setValor(payload.getValor());
        existing.setAtivo(payload.getAtivo());
        return beneficioRepository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        if (!beneficioRepository.existsById(id)) {
            throw new BeneficioNotFoundException("Benefício não encontrado");
        }
        beneficioRepository.deleteById(id);
    }
}
