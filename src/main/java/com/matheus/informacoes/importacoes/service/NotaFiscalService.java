package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.NotaFiscalEntity;
import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.repository.INotaFiscalRepository;
import com.matheus.informacoes.importacoes.database.repository.IProcessoRepository;
import com.matheus.informacoes.importacoes.dto.request.NotaFiscalRequestDto;
import com.matheus.informacoes.importacoes.dto.response.NotaFiscalResponseDto;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.NotaFiscalMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
@Transactional(readOnly = true)
public class NotaFiscalService {

    private final INotaFiscalRepository notaFiscalRepository;
    private final IProcessoRepository processoRepository;
    private final NotaFiscalMapper mapper;

    @Transactional
    public NotaFiscalResponseDto criarNotaFiscal(NotaFiscalRequestDto notaFiscalRequestDto) {
        ProcessoEntity processo = processoRepository.findById(notaFiscalRequestDto.getIdProcesso())
                .orElseThrow(() -> new NotFoundException("Processo não encontrado"));

        NotaFiscalEntity notafiscal = notaFiscalRepository.findBycodigo(notaFiscalRequestDto.getCodigo())
                .orElse(null);

        if (notafiscal != null) {
            throw new ConflictException("Codigo da NF já existente");
        }

        NotaFiscalEntity entity = mapper.toEntity(notaFiscalRequestDto);
        entity.setProcesso(processo);
        NotaFiscalEntity savedEntity = notaFiscalRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }
}
