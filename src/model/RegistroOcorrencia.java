package model;

import java.time.LocalDateTime;

public class RegistroOcorrencia {
    private int id;
    private int idPontoMonitoramento;
    private LocalDateTime dataOcorrencia;
    private String descricaoOcorrencia;
    private String status;

    // Construtor Vazio
    public RegistroOcorrencia() {
    }

    // Construtor com Atributos
    public RegistroOcorrencia(int id, int idPontoMonitoramento, LocalDateTime dataOcorrencia, String descricaoOcorrencia, String status) {
        this.id = id;
        this.idPontoMonitoramento = idPontoMonitoramento;
        this.dataOcorrencia = dataOcorrencia;
        this.descricaoOcorrencia = descricaoOcorrencia;
        this.status = status;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdPontoMonitoramento() { return idPontoMonitoramento; }
    public void setIdPontoMonitoramento(int idPontoMonitoramento) { this.idPontoMonitoramento = idPontoMonitoramento; }

    public LocalDateTime getDataOcorrencia() { return dataOcorrencia; }
    public void setDataOcorrencia(LocalDateTime dataOcorrencia) { this.dataOcorrencia = dataOcorrencia; }

    public String getDescricaoOcorrencia() { return descricaoOcorrencia; }
    public void setDescricaoOcorrencia(String descricaoOcorrencia) { this.descricaoOcorrencia = descricaoOcorrencia; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}