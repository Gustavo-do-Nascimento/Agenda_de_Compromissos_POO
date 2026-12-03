package DAO;

import entidades.Compromisso;
import entidades.Contato;
import entidades.Local;
import interfaces.ICRUDcompromisso;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

public class CompromissoDao implements ICRUDcompromisso {

    @Override
    public Compromisso inserir(Compromisso cp) {
        try {
            String sql = "insert into tb_compromissos(id_contato, id_local, data, hora, observacao) values(?,?,?,?,?)";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, cp.getContato().getId());
            stm.setInt(2, cp.getLocal().getId());
            stm.setString(3, cp.getData());
            stm.setString(4, cp.getHora());
            stm.setString(5, cp.getObservacao());
            stm.execute();
            return cp;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }

    @Override
    public Compromisso alterar(Compromisso cp) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void deletar(int id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Compromisso consultar(int id) {
        Compromisso cp = new Compromisso();
        try {
            String sql = "select c.id, c.data, c.hora, c.observacao, "
                       + "ct.id as id_contato, ct.nome as nome_contato, "
                       + "l.id as id_local, l.nome as nome_local "
                       + "from tb_compromissos c "
                       + "inner join tb_contatos ct on c.id_contato = ct.id "
                       + "inner join tb_locais l on c.id_local = l.id "
                       + "where c.id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                Contato ct = new Contato();
                ct.setId(rs.getInt("id_contato"));
                ct.setNome(rs.getString("nome_contato"));

                Local local = new Local();
                local.setId(rs.getInt("id_local"));
                local.setNome(rs.getString("nome_local"));

                cp.setId(rs.getInt("id"));
                cp.setContato(ct);
                cp.setLocal(local);
                cp.setData(rs.getString("data"));
                cp.setHora(rs.getString("hora"));
                cp.setObservacao(rs.getString("observacao"));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return cp;
    }

    @Override
    public List<Compromisso> consultar() {
        List<Compromisso> compromissos = new ArrayList<>();
        try {
            String sql = "select c.id, c.data, c.hora, c.observacao, "
                       + "ct.id as id_contato, ct.nome as nome_contato, "
                       + "l.id as id_local, l.nome as nome_local "
                       + "from tb_compromissos c "
                       + "inner join tb_contatos ct on c.id_contato = ct.id "
                       + "inner join tb_locais l on c.id_local = l.id "
                       + "order by c.id";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Contato ct = new Contato();
                ct.setId(rs.getInt("id_contato"));
                ct.setNome(rs.getString("nome_contato"));

                Local local = new Local();
                local.setId(rs.getInt("id_local"));
                local.setNome(rs.getString("nome_local"));

                Compromisso cp = new Compromisso();
                cp.setId(rs.getInt("id"));
                cp.setContato(ct);
                cp.setLocal(local);
                cp.setData(rs.getString("data"));
                cp.setHora(rs.getString("hora"));
                cp.setObservacao(rs.getString("observacao"));
                compromissos.add(cp);
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return compromissos;
    }
}
