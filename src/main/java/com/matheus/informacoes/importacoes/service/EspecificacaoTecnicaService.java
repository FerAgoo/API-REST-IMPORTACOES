package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.EspecificacaoTecnicaEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.database.repository.IEspecificacaoTecnicaRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.dto.request.EspecificacaoTecnicaDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EspecificacaoTecnicaService {

    private final IEspecificacaoTecnicaRepository especificacaoTecnicaRepository;
    private final IProdutoRepository produtoRepository;

    public void criarEspecificacaoTecnica(EspecificacaoTecnicaDto especificacaoTecnicaDto) throws NotFoundException, BadRequestException {

        ProdutosEntity produto = produtoRepository.findById(especificacaoTecnicaDto.getIdProduto())
                .orElseThrow(() -> new NotFoundException("O Id do produto informado não existe"));

        EspecificacaoTecnicaEntity especificacaoTecnica = especificacaoTecnicaRepository.findById(especificacaoTecnicaDto.getIdProduto())
                        .orElse(null);

        if (especificacaoTecnica != null) {
            throw new BadRequestException(" O Produto já possui uma especificação técnica");
        }

        especificacaoTecnicaRepository.save(EspecificacaoTecnicaEntity.builder()
                .pixelModulo(especificacaoTecnicaDto.getPixelModulo())
                .pixelGabinete(especificacaoTecnicaDto.getPixelGabinete())
                .tamanhoModulo(especificacaoTecnicaDto.getTamanhoModulo())
                .tamanhoGabinete(especificacaoTecnicaDto.getTamanhoGabinete())
                .nits(especificacaoTecnicaDto.getNits())
                .temperaturaCor(especificacaoTecnicaDto.getTemperaturaCor())
                .anguloVisao(especificacaoTecnicaDto.getAnguloVisao())
                .refreshRate(especificacaoTecnicaDto.getRefreshRate())
                .grayScale(especificacaoTecnicaDto.getGrayScale())
                .contraste(especificacaoTecnicaDto.getContraste())
                .materialGabinete(especificacaoTecnicaDto.getMaterialGabinete())
                .produtos(produto)
                .build());
    }
}
