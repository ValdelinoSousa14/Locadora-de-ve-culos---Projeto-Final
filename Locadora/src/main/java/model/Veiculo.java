package model;

public class Veiculo {
    private int numero;
    private String placa;

    public Veiculo(int numero, String placa) {
        this.numero = numero;
        this.placa = placa;
    }

    public int getNumero() { return numero; }
    public String getPlaca() { return placa; }
}
