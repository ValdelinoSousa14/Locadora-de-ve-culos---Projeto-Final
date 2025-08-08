package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Cliente;
import model.Veiculo;

public class VeiculoDAO {
    public boolean inserir(Veiculo veiculo) throws SQLException, ExceptionDAO {
        PreparedStatement stmt = null;
        Connection conn = null;
        
        try{
        conn = new ConexaoDAO().getConnection();
        String sql = "INSERT INTO veiculo (numero, placa) VALUES (?, ?)";
        if(conn != null){
                stmt = conn.prepareStatement(sql);
                stmt.setInt(1, veiculo.getNumero());
                stmt.setString(2, veiculo.getPlaca());
                stmt.executeUpdate();
                
                return true;
        }else{
            JOptionPane.showMessageDialog(null, "Erro na conexão");
             return false;
        }

        }catch (SQLException ex){
                throw new ExceptionDAO("Erro ao cadastrar veiculo : "+ ex); 
        }finally{
            ConexaoDAO.fecharConexao(conn);
            ConexaoDAO.fecharPreparedStatement(stmt);
        }

    }

    public List<Veiculo> listarTodos() throws SQLException, ExceptionDAO {
        
        List<Veiculo> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        
        conn = new ConexaoDAO().getConnection();
        if (conn != null){
        String sql = "SELECT * FROM Veiculo";
        stmt = (PreparedStatement) conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            lista.add(new Veiculo(rs.getInt("numero"), rs.getString("placa")));
        }
        rs.close();
        stmt.close();
        return lista;
    }
        return null;
    }
}
