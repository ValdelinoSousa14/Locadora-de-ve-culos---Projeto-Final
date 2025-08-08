package model;

public class Cliente {
    private String cnh;
    private String nome;

    public Cliente(String cnh, String nome) {
        this.cnh = cnh;
        this.nome = nome;
    }

    public String getCnh() { return cnh; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}
