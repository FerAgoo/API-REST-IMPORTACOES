package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.dto.EspecificacaoTecnicaDto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEspecificacoesConfiguracaoRepository extends JpaRepository<EspecificacaoTecnicaDto, Integer> {
}
