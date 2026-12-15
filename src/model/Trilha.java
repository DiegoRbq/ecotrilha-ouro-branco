package model;

public class Trilha {
    private int id;
    private String nomeTrilha;
    private String dificuldade;
    private String setor;

    // Construtor Vazio
    public Trilha() {
    }

    // Construtor com Atributos
    public Trilha(int id, String nomeTrilha, String dificuldade, String setor) {
        this.id = id;
        this.nomeTrilha = nomeTrilha;
        this.dificuldade = dificuldade;
        this.setor = setor;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNomeTrilha() { return nomeTrilha; }
    public void setNomeTrilha(String nomeTrilha) { this.nomeTrilha = nomeTrilha; }

    public String getDificuldade() { return dificuldade; }
    public void setDificuldade(String dificuldade) { this.dificuldade = dificuldade; }

    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }
}