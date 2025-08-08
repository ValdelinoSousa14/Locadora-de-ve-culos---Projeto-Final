package controller;

import DAO.ExceptionDAO;
import DAO.VeiculoDAO;
import dao.ClienteDAO;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import model.Cliente;
import model.Veiculo;

public class VeiculoController {
        private VeiculoDAO veiculoDAO;

    public VeiculoController( ) {
        this.veiculoDAO = new VeiculoDAO();
    }

    public void adicionarVeiculo(int numero, String placa) throws SQLException, ExceptionDAO {
        boolean dc;
        Veiculo veiculo = new Veiculo(numero, placa);
        dc = veiculoDAO.inserir(veiculo);
        if(dc){
            JOptionPane.showMessageDialog(null, "Cadastrado com sucesso");
        }else{
            JOptionPane.showMessageDialog(null, "erro ao cadastrar");
        }
    }

    public List<Veiculo> listarVeiculos() throws SQLException, ExceptionDAO {
        return veiculoDAO.listarTodos();
    }
}
