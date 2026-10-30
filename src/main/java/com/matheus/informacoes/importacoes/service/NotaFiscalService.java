package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.NotaFiscalEntity;
import com.matheus.informacoes.importacoes.database.model.ProcessoEntity;
import com.matheus.informacoes.importacoes.database.repository.INotaFiscalRepository;
import com.matheus.informacoes.importacoes.database.repository.IProcessoRepository;
import com.matheus.informacoes.importacoes.dto.request.NotaFiscalDto;
import com.matheus.informacoes.importacoes.dto.response.NotaFiscalResponseDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import com.matheus.informacoes.importacoes.mapper.NotaFiscalMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class NotaFiscalService {

    private final INotaFiscalRepository notaFiscalRepository;
    private final IProcessoRepository processoRepository;
    private final NotaFiscalMapper mapper;

    public NotaFiscalResponseDto criarNotaFiscal(NotaFiscalDto notaFiscalDto) {
        ProcessoEntity processo = processoRepository.findById(notaFiscalDto.getIdProcesso())
                .orElseThrow(() -> new NotFoundException("Processo não encontrado"));

        NotaFiscalEntity notafiscal = notaFiscalRepository.findBycodigo(notaFiscalDto.getCodigo())
                .orElse(null);

        if (notafiscal != null) {
            throw new ConflictException("Codigo da NF já existente");
        }

        NotaFiscalEntity entity = mapper.toEntity(notaFiscalDto);
        entity.setProcesso(processo);
        NotaFiscalEntity savedEntity = notaFiscalRepository.save(entity);
        return mapper.toResponse(savedEntity);
    }
}
