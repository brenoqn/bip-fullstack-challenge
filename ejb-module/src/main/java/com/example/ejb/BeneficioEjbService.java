package com.example.ejb;

import java.math.BigDecimal;

import com.example.ejb.exception.BeneficioNotFoundException;
import com.example.ejb.exception.TransferBusinessException;
import com.example.ejb.exception.TransferValidationException;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceContext;

@Stateless
public class BeneficioEjbService {

    @PersistenceContext
    private EntityManager em;

    public BeneficioEjbService() {
    }

    public BeneficioEjbService(EntityManager entityManager) {
        this.em = entityManager;
    }

    public void transfer(Long fromId, Long toId, BigDecimal amount) {
        if (fromId == null || toId == null || amount == null || amount.signum() <= 0 || fromId.equals(toId)) {
            throw new TransferValidationException("Valor de transferência inválido");
        }

        Long firstId = fromId < toId ? fromId : toId;
        Long secondId = fromId < toId ? toId : fromId;

        Beneficio first = em.find(Beneficio.class, firstId, LockModeType.PESSIMISTIC_WRITE);
        if (first == null) {
            throw new BeneficioNotFoundException("Benefício não encontrado");
        }

        Beneficio second = em.find(Beneficio.class, secondId, LockModeType.PESSIMISTIC_WRITE);
        if (second == null) {
            throw new BeneficioNotFoundException("Benefício não encontrado");
        }

        Beneficio from = fromId.equals(firstId) ? first : second;
        Beneficio to = toId.equals(firstId) ? first : second;

        BigDecimal fromValor = from.getValor();
        if (fromValor == null) {
            throw new TransferBusinessException("Saldo inválido para o benefício de origem");
        }
        if (fromValor.compareTo(amount) < 0) {
            throw new TransferBusinessException("Saldo insuficiente");
        }

        BigDecimal toValor = to.getValor();
        if (toValor == null) {
            throw new TransferBusinessException("Saldo inválido para o benefício de destino");
        }

        from.setValor(fromValor.subtract(amount));
        to.setValor(toValor.add(amount));

        em.flush();
    }
}
