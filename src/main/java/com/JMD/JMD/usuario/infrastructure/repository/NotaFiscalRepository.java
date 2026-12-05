package com.JMD.JMD.usuario.infrastructure.repository;

import com.JMD.JMD.usuario.infrastructure.entity.NotaFiscal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NotaFiscalRepository extends JpaRepository<NotaFiscal, Long> {
}
