package org.serratec.trabalho01.exception;

import java.time.LocalDateTime;
import java.util.List;

public class ErroResposta {

    private LocalDateTime timestamp;
    private int status;
    private String mensagem;
    private List<String> erros;

    public ErroResposta(LocalDateTime timestamp, int status, String mensagem, List<String> erros) {
        this.timestamp = timestamp;
        this.status = status;
        this.mensagem = mensagem;
        this.erros = erros;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getMensagem() {
        return mensagem;
    }

    public List<String> getErros() {
        return erros;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public void setErros(List<String> erros) {
        this.erros = erros;
    }
}
