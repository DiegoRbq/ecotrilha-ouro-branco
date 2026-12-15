package model;

import java.time.LocalDateTime;

public class RegistroAcesso {
    private int id;
    private int idVisitante;
    private int idTrilha;
    private LocalDateTime dataHoraEntrada;
    private LocalDateTime dataHoraSaida;

    // Construtor Vazio
    public RegistroAcesso() {
    }

    // Construtor com Atributos
    public RegistroAcesso(int id, int idVisitante, int idTrilha, LocalDateTime dataHoraEntrada, LocalDateTime dataHoraSaida) {
        this.id = id;
        this.idVisitante = idVisitante;
        this.idTrilha = idTrilha;
        this.dataHoraEntrada = dataHoraEntrada;
        this.dataHoraSaida = dataHoraSaida;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdVisitante() { return idVisitante; }
    public void setIdVisitante(int idVisitante) { this.idVisitante = idVisitante; }

    public int getIdTrilha() { return idTrilha; }
    public void setIdTrilha(int idTrilha) { this.idTrilha = idTrilha; }

    public LocalDateTime getDataHoraEntrada() { return dataHoraEntrada; }
    public void setDataHoraEntrada(LocalDateTime dataHoraEntrada) { this.dataHoraEntrada = dataHoraEntrada; }

    public LocalDateTime getDataHoraSaida() { return dataHoraSaida; }
    public void setDataHoraSaida(LocalDateTime dataHoraSaida) { this.dataHoraSaida = dataHoraSaida; }
}