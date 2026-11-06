package com.matheus.informacoes.importacoes.database.repository;

import com.matheus.informacoes.importacoes.database.model.EspecificacoesConfiguracaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface IEspecificacoesConfiguracaoRepository extends JpaRepository<EspecificacoesConfiguracaoEntity, Integer>,
        JpaSpecificationExecutor<EspecificacoesConfiguracaoEntity> {
    List<EspecificacoesConfiguracaoEntity> findByItemProcesso_Iditem(Integer idItem);
}
