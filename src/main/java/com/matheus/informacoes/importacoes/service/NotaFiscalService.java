package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.FabricanteEntity;
import com.matheus.informacoes.importacoes.database.model.NotaFiscalEntity;
import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.database.repository.IFabricanteRepository;
import com.matheus.informacoes.importacoes.database.repository.INotaFiscalRepository;
import com.matheus.informacoes.importacoes.database.repository.IProcessoRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.dto.NotaFiscalDto;
import com.matheus.informacoes.importacoes.dto.ProdutosDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class NotaFiscalService {

    private final INotaFiscalRepository notaFiscalRepository;
    private final IProcessoRepository processoRepository;

    public void criarNotaFiscal(NotaFiscalDto notaFiscalDto) throws BadRequestException, NotFoundException {
        ProcessoEntity processo = processoRepository.findById(notaFiscalDto.getIdProcesso())
                .orElseThrow(() -> new NotFoundException("Processo não encontrado"));

        NotaFiscalEntity notafiscal = notaFiscalRepository.findBycodigo(notaFiscalDto.getCodigo())
                .orElse(null);

        if (notafiscal != null) {
            throw new BadRequestException("Codigo da NF já existente");
        }

        notaFiscalRepository.save(NotaFiscalEntity.builder()
                        .codigo(notaFiscalDto.getCodigo())
                        .processo(processo)
                        .build());
    }
}
