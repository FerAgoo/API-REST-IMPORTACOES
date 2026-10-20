package com.matheus.informacoes.importacoes.service;

import com.matheus.informacoes.importacoes.database.model.DatasheetEntity;
import com.matheus.informacoes.importacoes.database.model.ProdutosEntity;
import com.matheus.informacoes.importacoes.database.repository.IDatasheetRepository;
import com.matheus.informacoes.importacoes.database.repository.IProdutoRepository;
import com.matheus.informacoes.importacoes.dto.DatasheetDto;
import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class DatasheetService {

    private final IDatasheetRepository datasheetRepository;
    private final IProdutoRepository produtoRepository;

    public void criarDatasheet(DatasheetDto datasheetDto) throws NotFoundException, BadRequestException {
        ProdutosEntity produto = produtoRepository.findById(datasheetDto.getIdProduto())
            .orElseThrow(() -> new NotFoundException("O id de produto informado não existe"));

        DatasheetEntity datasheet = datasheetRepository.findById(datasheetDto.getIdProduto())
                .orElse(null);

            if (datasheet != null) {
                throw new BadRequestException("O produto já possui um datasheet cadastrado");
            }

            datasheetRepository.save(DatasheetEntity.builder()
                    .dsTipoLed(datasheetDto.getDsTipoLed())
                    .dsManutencao(datasheetDto.getDsManutencao())
                    .dsTensaoOperacao(datasheetDto.getDsTensaoOperacao())
                    .dsFrequencia(datasheetDto.getDsFrequencia())
                    .dsConsumoMax(datasheetDto.getDsConsumoMax())
                    .dsConsumoMed(datasheetDto.getDsConsumoMed())
                    .dsTemperaturaOperacao(datasheetDto.getDsTemperaturaOperacao())
                    .dsIpFrontal(datasheetDto.getDsIpFrontal())
                    .dsIpTraseiro(datasheetDto.getDsIpTraseiro())
                    .dsPesoM2(datasheetDto.getDsPesoM2())
                    .produtos(produto)
                    .build());
    }
}
