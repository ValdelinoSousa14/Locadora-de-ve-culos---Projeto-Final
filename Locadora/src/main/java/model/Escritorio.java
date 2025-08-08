package model;

public class Escritorio {
    private int numero;
    private String local;

    public Escritorio(int numero, String local) {
        this.numero = numero;
        this.local = local;
    }

    public int getNumero() { return numero; }
    public String getLocal() { return local; }
}
