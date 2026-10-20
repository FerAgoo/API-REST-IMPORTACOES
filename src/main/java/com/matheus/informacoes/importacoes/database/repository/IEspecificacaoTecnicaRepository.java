package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.EspecificacaoTecnicaEntity;
import com.matheus.informacoes.importacoes.database.model.EspecificacoesConfiguracaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEspecificacaoTecnicaRepository extends JpaRepository<EspecificacaoTecnicaEntity, Integer> {
}
