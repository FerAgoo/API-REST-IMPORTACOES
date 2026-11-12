package com.matheus.informacoes.importacoes.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
    public NotaFiscalResponseDto criarNotaFiscal(Integer idProcesso, NotaFiscalRequestDto notaFiscalRequestDto) {
        ProcessoEntity processo = processoRepository.findById(idProcesso)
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

    public Page<NotaFiscalResponseDto> listar(Pageable pageable) {
        return notaFiscalRepository.findAll(pageable).map(mapper::toResponse);
    }

    public NotaFiscalResponseDto buscarPorId(Integer id) {
        NotaFiscalEntity notaFiscal = notaFiscalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Nota fiscal não encontrada"));

        return mapper.toResponse(notaFiscal);
    }

    @Transactional
    public NotaFiscalResponseDto atualizar(Integer id, NotaFiscalRequestDto dto) {
        NotaFiscalEntity notaFiscal = notaFiscalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Nota fiscal não encontrada"));

        validarCodigoUnico(dto.getCodigo(), id);

        mapper.updateEntity(dto, notaFiscal);
        return mapper.toResponse(notaFiscalRepository.save(notaFiscal));
    }

    @Transactional
    public void deletar(Integer id) {
        NotaFiscalEntity notaFiscal = notaFiscalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Nota fiscal não encontrada"));

        notaFiscalRepository.delete(notaFiscal);
    }

    private void validarCodigoUnico(String codigo, Integer idNotaFiscalAtual) {
        notaFiscalRepository.findBycodigo(codigo)
                .filter(existente -> !existente.getIdNF().equals(idNotaFiscalAtual))
                .ifPresent(existente -> {
                    throw new ConflictException("Codigo da NF já existente");
                });
    }
}
