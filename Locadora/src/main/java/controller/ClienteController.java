package controller;

import DAO.ExceptionDAO;
import dao.ClienteDAO;
import model.Cliente;
import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;

public class ClienteController {
    private ClienteDAO clienteDAO;

    public ClienteController( ) {
        this.clienteDAO = new ClienteDAO();
    }

    public void adicionarCliente(String cnh, String nome) throws SQLException, ExceptionDAO {
        boolean dc;
        Cliente cliente = new Cliente(cnh, nome);
        dc = clienteDAO.inserir(cliente);
        if(dc){
            JOptionPane.showMessageDialog(null, "Cadastrado com sucesso");
        }
    }

    public List<Cliente> listarClientes() throws SQLException, ExceptionDAO {
        return clienteDAO.listarTodos();
    }
}
