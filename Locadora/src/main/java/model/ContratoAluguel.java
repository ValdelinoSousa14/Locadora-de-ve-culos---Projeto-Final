package model;

import java.sql.Date;

public class ContratoAluguel {
    private int numero;
    private Date data;
    private int duracao;
    private String clienteCnh;
    private int veiculoNumero;
    private int escritorioNumero;

    public ContratoAluguel(int numero, Date data, int duracao, String clienteCnh, int veiculoNumero, int escritorioNumero) {
        this.numero = numero;
        this.data = data;
        this.duracao = duracao;
        this.clienteCnh = clienteCnh;
        this.veiculoNumero = veiculoNumero;
        this.escritorioNumero = escritorioNumero;
    }

    public int getNumero() { return numero; }
    public Date getData() { return data; }
    public int getDuracao() { return duracao; }
    public String getClienteCnh() { return clienteCnh; }
    public int getVeiculoNumero() { return veiculoNumero; }
    public int getEscritorioNumero() { return escritorioNumero; }
}
