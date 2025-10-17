package org.serratec.trabalho01.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.serratec.trabalho01.exception.ErroResposta;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class ControllerExceptionHandler extends ResponseEntityExceptionHandler {

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {

        List<String> erros = new ArrayList<>();
        for (FieldError er : ex.getBindingResult().getFieldErrors()) {
            erros.add(er.getField() + ": " + er.getDefaultMessage());
        }

        ErroResposta erroResposta = new ErroResposta(
                LocalDateTime.now(),
                status.value(),
                "Falha na validação dos dados de entrada.",
                erros
        );

        return new ResponseEntity<>(erroResposta, headers, status);
    }
    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {

        List<String> erros = new ArrayList<>();
        erros.add("JSON inválido: " + ex.getMessage());

        ErroResposta erroResposta = new ErroResposta(
                LocalDateTime.now(),
                status.value(),
                "Erro ao processar o JSON de entrada.",
                erros
        );

        return new ResponseEntity<>(erroResposta, headers, status);
    }
}
