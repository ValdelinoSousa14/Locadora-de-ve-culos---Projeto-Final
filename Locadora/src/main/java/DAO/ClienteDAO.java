package dao;

import DAO.ConexaoDAO;
import static DAO.ConexaoDAO.fecharConexao;
import DAO.ExceptionDAO;
import model.Cliente;
import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;

public class ClienteDAO {
    public ClienteDAO() {

    }

    public boolean inserir(Cliente cliente) throws SQLException, ExceptionDAO {
        PreparedStatement stmt = null;
        Connection conn = null;
        
        try{
        conn = new ConexaoDAO().getConnection();
        String sql = "INSERT INTO Cliente (cnh, nome) VALUES (?, ?)";
        if(conn != null){
                stmt = conn.prepareStatement(sql);
                stmt.setString(1, cliente.getCnh());
                stmt.setString(2, cliente.getNome());
                stmt.executeUpdate();
                
                return true;
        }else{
            JOptionPane.showMessageDialog(null, "Erro na conexão");
             return false;
        }

        }catch (SQLException ex){
                throw new ExceptionDAO("Erro ao cadastrar cliente : "+ ex); 
        }finally{
            ConexaoDAO.fecharConexao(conn);
            ConexaoDAO.fecharPreparedStatement(stmt);
        }

    }

    public List<Cliente> listarTodos() throws SQLException, ExceptionDAO {
        
        List<Cliente> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        
        conn = new ConexaoDAO().getConnection();
        if (conn != null){
        String sql = "SELECT * FROM Cliente";
        stmt = (PreparedStatement) conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            lista.add(new Cliente(rs.getString("cnh"), rs.getString("nome")));
        }
        rs.close();
        stmt.close();
        return lista;
    }
        return null;
    }
}
