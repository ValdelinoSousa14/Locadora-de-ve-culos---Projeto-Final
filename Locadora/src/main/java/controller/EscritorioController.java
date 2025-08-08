
package controller;

import DAO.ExceptionDAO;
import dao.ClienteDAO;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import model.Cliente;
import model.Escritorio;
import DAO.EscritorioDAO;

public class EscritorioController {
    private EscritorioDAO escritorioDAO;
            
        public EscritorioController( ) {
        this.escritorioDAO = new EscritorioDAO();
    }

    public void adicionarEscritorios(int numero, String local) throws SQLException, ExceptionDAO {
        boolean dc;
        Escritorio escritorio = new Escritorio(numero, local);
        dc = escritorioDAO.inserir(escritorio);
        if(dc){
            JOptionPane.showMessageDialog(null, "Cadastrado com sucesso");
        }
    }

    public List<Escritorio> listarEscritorios() throws SQLException, ExceptionDAO {
        return escritorioDAO.listarTodos();
    }
}
