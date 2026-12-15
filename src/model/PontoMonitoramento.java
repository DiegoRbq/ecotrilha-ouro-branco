package model;

public class PontoMonitoramento {
    private int id;
    private String nomePonto;
    private String descricao;
    private String tipoRecurso;

    // Construtor Vazio
    public PontoMonitoramento() {
    }

    // Construtor com Atributos
    public PontoMonitoramento(int id, String nomePonto, String descricao, String tipoRecurso) {
        this.id = id;
        this.nomePonto = nomePonto;
        this.descricao = descricao;
        this.tipoRecurso = tipoRecurso;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNomePonto() { return nomePonto; }
    public void setNomePonto(String nomePonto) { this.nomePonto = nomePonto; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getTipoRecurso() { return tipoRecurso; }
    public void setTipoRecurso(String tipoRecurso) { this.tipoRecurso = tipoRecurso; }
}