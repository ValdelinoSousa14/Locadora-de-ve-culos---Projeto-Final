package controller;

import DAO.ExceptionDAO;
import dao.ContratoAluguelDAO;
import model.ContratoAluguel;
import java.sql.*;
import javax.swing.JOptionPane;

public class ContratoAluguelController {

    public ContratoAluguelController() {
        
    }

    public void criarContrato(int numero, Date data, int duracao, String clienteCnh, int veiculoNumero, int escritorioNumero) throws SQLException, ExceptionDAO {
        ContratoAluguelDAO dao = new ContratoAluguelDAO();
        boolean dc;
        ContratoAluguel contrato = new ContratoAluguel(numero, data, duracao, clienteCnh, veiculoNumero, escritorioNumero);
        dc = dao.inserir(contrato);
        
        if (dc){
            JOptionPane.showMessageDialog(null, "Alugado com sucesso!!");
        }else{
            JOptionPane.showMessageDialog(null, "Erro ao alugar!!");
        }
    }
}
