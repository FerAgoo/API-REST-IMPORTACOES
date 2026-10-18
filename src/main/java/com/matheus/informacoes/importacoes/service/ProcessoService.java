package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.repository.IFabricanteRepository;
import com.matheus.informacoes.importacoes.database.repository.IProcessoRepository;
import com.matheus.informacoes.importacoes.dto.FabricanteDto;
import com.matheus.informacoes.importacoes.dto.ProcessoDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProcessoService {

    private final IProcessoRepository processoRepository;
    private final IFabricanteRepository fabricanteRepository;

    public void criarProcesso(ProcessoDto processoDto) throws BadRequestException, NotFoundException {
        FabricanteEntity fabricante = fabricanteRepository.findById(processoDto.getFabricante())
                .orElseThrow(() -> new NotFoundException("Fabricante nao encontrado"));


        ProcessoEntity processo = processoRepository.findByCodigoProcesso(processoDto.getCodigoProcesso())
                .orElse(null);

        if(processo != null){
            throw new BadRequestException("Codigo do processo ja existe");
        }

        processoRepository.save(ProcessoEntity.builder()
                        .codigoProcesso(processoDto.getCodigoProcesso())
                        .modal(processoDto.getModal())
                        .trade(processoDto.getTrade())
                        .fabricante(fabricante)
                        .build());
    }
    public ProcessoEntity getProcessoByCodigo(String codigoProcesso) throws NotFoundException {
        return processoRepository.findByCodigoProcesso(codigoProcesso)
                .orElseThrow(() -> new NotFoundException("Processo não encontrado"));
    }

}
