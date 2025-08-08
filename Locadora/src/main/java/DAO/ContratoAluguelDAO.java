package dao;

import DAO.ConexaoDAO;
import DAO.ExceptionDAO;
import model.ContratoAluguel;
import java.sql.*;


public class ContratoAluguelDAO {

    public ContratoAluguelDAO() {

    }

    public boolean inserir(ContratoAluguel contrato) throws SQLException, ExceptionDAO {
        PreparedStatement stmt = null;
        Connection conn = null;
        
        try{
            conn = new ConexaoDAO().getConnection();
            String sql = "INSERT INTO ContratoAluguel (numero, data, duracao, cliente_cnh, veiculo_numero, escritorio_numero) VALUES (?, ?, ?, ?, ?, ?)";
        if(conn != null){
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, contrato.getNumero());
            stmt.setDate(2, contrato.getData());
            stmt.setInt(3, contrato.getDuracao());
            stmt.setString(4, contrato.getClienteCnh());
            stmt.setInt(5, contrato.getVeiculoNumero());
            stmt.setInt(6, contrato.getEscritorioNumero());
            stmt.executeUpdate();
            return true;
        }else{
            return false;
        }
        }catch(SQLException ex){
            throw new ExceptionDAO("Erro ao cadastrar cliente : "+ ex); 
        }finally{
            ConexaoDAO.fecharConexao(conn);
            ConexaoDAO.fecharPreparedStatement(stmt);
        }
    }
}
