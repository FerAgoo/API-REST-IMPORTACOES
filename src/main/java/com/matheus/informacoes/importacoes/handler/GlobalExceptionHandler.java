package com.matheus.informacoes.importacoes.handler;

import com.matheus.informacoes.importacoes.exception.BadRequestException;
import com.matheus.informacoes.importacoes.exception.CampoInvalido;
import com.matheus.informacoes.importacoes.exception.ConflictException;
import com.matheus.informacoes.importacoes.exception.ErrorResponse;
import com.matheus.informacoes.importacoes.exception.NotFoundException;
import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String MENSAGEM_CORPO_ILEGIVEL = "Corpo da requisição inválido: verifique se o JSON está bem formado, "
            + "se as datas estão no formato AAAA-MM-DD e se os valores de status existem";

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> handleConflict(ConflictException ex) {
        return responder(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequestException(BadRequestException ex) {
        return responder(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundException(NotFoundException ex) {
        return responder(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidacao(MethodArgumentNotValidException ex) {
        List<CampoInvalido> erros = ex.getBindingResult().getFieldErrors().stream()
                .map(erro -> new CampoInvalido(erro.getField(), erro.getDefaultMessage()))
                .toList();

        return responder(HttpStatus.BAD_REQUEST, "Dados inválidos", erros);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleCorpoIlegivel(HttpMessageNotReadableException ex) {
        return responder(HttpStatus.BAD_REQUEST, MENSAGEM_CORPO_ILEGIVEL);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleParametroInvalido(MethodArgumentTypeMismatchException ex) {
        String mensagem = "Valor inválido para o parâmetro '%s': %s. %s"
                .formatted(ex.getName(), ex.getValue(), dicaDeFormato(ex.getRequiredType()));

        return responder(HttpStatus.BAD_REQUEST, mensagem.trim());
    }

    @ExceptionHandler(PropertyReferenceException.class)
    public ResponseEntity<ErrorResponse> handleOrdenacaoInvalida(PropertyReferenceException ex) {
        String mensagem = "Campo de ordenação inválido: '%s'".formatted(ex.getPropertyName());

        return responder(HttpStatus.BAD_REQUEST, mensagem);
    }

    private ResponseEntity<ErrorResponse> responder(HttpStatus status, String mensagem) {
        return responder(status, mensagem, null);
    }

    private ResponseEntity<ErrorResponse> responder(HttpStatus status, String mensagem, List<CampoInvalido> erros) {
        ErrorResponse corpo = ErrorResponse.builder()
                .message(mensagem)
                .status(status.value())
                .erros(erros)
                .build();
        return ResponseEntity.status(status).body(corpo);
    }

    private String dicaDeFormato(Class<?> tipoEsperado) {
        if (tipoEsperado == null) {
            return "";
        }

        if (tipoEsperado.isEnum()) {
            String valoresAceitos = Arrays.stream(tipoEsperado.getEnumConstants())
                    .map(Object::toString)
                    .collect(Collectors.joining(", "));
            return "Valores aceitos: " + valoresAceitos;
        }

        if (LocalDate.class.equals(tipoEsperado)) {
            return "Use o formato AAAA-MM-DD";
        }

        return "Tipo esperado: " + tipoEsperado.getSimpleName();
    }
}
