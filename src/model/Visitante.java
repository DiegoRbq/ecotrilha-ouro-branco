package model;

public class Visitante {
    private int id;
    private String nome;
    private String cpf;
    private String telefone;
    private String contatoEmergencia;
    private String placaVeiculo;
    private String cnhCondutor;

    // Construtor Vazio caso queira instanciar o objeto primeiro e preencher os dados depois usando os setters
    public Visitante() {
    }

    // Construtor com Atributos
    public Visitante(int id, String nome, String cpf, String telefone, String contatoEmergencia, String placaVeiculo, String cnhCondutor) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.contatoEmergencia = contatoEmergencia;
        this.placaVeiculo = placaVeiculo;
        this.cnhCondutor = cnhCondutor;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getContatoEmergencia() { return contatoEmergencia; }
    public void setContatoEmergencia(String contatoEmergencia) { this.contatoEmergencia = contatoEmergencia; }

    public String getPlacaVeiculo() { return placaVeiculo; }
    public void setPlacaVeiculo(String placaVeiculo) { this.placaVeiculo = placaVeiculo; }

    public String getCnhCondutor() { return cnhCondutor; }
    public void setCnhCondutor(String cnhCondutor) { this.cnhCondutor = cnhCondutor; }
}