package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Cliente;
import model.Escritorio;


public class EscritorioDAO {
    public EscritorioDAO() {

    }

    public boolean inserir(Escritorio escritorio) throws SQLException, ExceptionDAO {
        PreparedStatement stmt = null;
        Connection conn = null;
        
        try{
        conn = new ConexaoDAO().getConnection();
        String sql = "INSERT INTO escritorio (numero, local) VALUES (?, ?)";
        if(conn != null){
                stmt = conn.prepareStatement(sql);
                stmt.setInt(1, escritorio.getNumero());
                stmt.setString(2, escritorio.getLocal());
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

    public List<Escritorio> listarTodos() throws SQLException, ExceptionDAO {
        
        List<Escritorio> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        
        conn = new ConexaoDAO().getConnection();
        if (conn != null){
        String sql = "SELECT * FROM escritorio";
        stmt = (PreparedStatement) conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            lista.add(new Escritorio(rs.getInt("numero"), rs.getString("local")));
        }
        rs.close();
        stmt.close();
        return lista;
    }
        return null;
    } 
}
