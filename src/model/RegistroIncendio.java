package model;

import java.time.LocalDateTime;

public class RegistroIncendio {
    private int id;
    private int idPontoMonitoramento;
    private LocalDateTime dataAbertura;
    private String status;
    private String relatoOcorrencia;
    private boolean emitidoPorChefia;

    // Construtor Vazio
    public RegistroIncendio() {
    }

    // Construtor com Atributos
    public RegistroIncendio(int id, int idPontoMonitoramento, LocalDateTime dataAbertura, String status, String relatoOcorrencia, boolean emitidoPorChefia) {
        this.id = id;
        this.idPontoMonitoramento = idPontoMonitoramento;
        this.dataAbertura = dataAbertura;
        this.status = status;
        this.relatoOcorrencia = relatoOcorrencia;
        this.emitidoPorChefia = emitidoPorChefia;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdPontoMonitoramento() { return idPontoMonitoramento; }
    public void setIdPontoMonitoramento(int idPontoMonitoramento) { this.idPontoMonitoramento = idPontoMonitoramento; }

    public LocalDateTime getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDateTime dataAbertura) { this.dataAbertura = dataAbertura; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getRelatoOcorrencia() { return relatoOcorrencia; }
    public void setRelatoOcorrencia(String relatoOcorrencia) { this.relatoOcorrencia = relatoOcorrencia; }

    public boolean isEmitidoPorChefia() { return emitidoPorChefia; }
    public void setEmitidoPorChefia(boolean emitidoPorChefia) { this.emitidoPorChefia = emitidoPorChefia; }
}