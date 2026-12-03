package DAO;

import entidades.Local;
import interfaces.ICRUDlocal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

public class LocalDao implements ICRUDlocal {

    @Override
    public Local inserir(Local local) {
        try {
            String sql = "insert into tb_locais(nome, endereco, nome_responsavel, celular_responsavel, email_responsavel) values(?,?,?,?,?)";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setString(1, local.getNome());
            stm.setString(2, local.getEndereco());
            stm.setString(3, local.getNomeResponsavel());
            stm.setString(4, local.getCelularResponsavel());
            stm.setString(5, local.getEmailResponsavel());
            stm.execute();
            return local;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }

    @Override
    public Local alterar(Local local) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void deletar(int id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Local consultar(int id) {
        Local local = new Local();
        try {
            String sql = "select * from tb_locais where id = ?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                local.setId(rs.getInt("id"));
                local.setNome(rs.getString("nome"));
                local.setEndereco(rs.getString("endereco"));
                local.setNomeResponsavel(rs.getString("nome_responsavel"));
                local.setCelularResponsavel(rs.getString("celular_responsavel"));
                local.setEmailResponsavel(rs.getString("email_responsavel"));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return local;
    }

    @Override
    public List<Local> consultar() {
        List<Local> locais = new ArrayList<>();
        try {
            String sql = "select * from tb_locais";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Local local = new Local();
                local.setId(rs.getInt("id"));
                local.setNome(rs.getString("nome"));
                local.setEndereco(rs.getString("endereco"));
                local.setNomeResponsavel(rs.getString("nome_responsavel"));
                local.setCelularResponsavel(rs.getString("celular_responsavel"));
                local.setEmailResponsavel(rs.getString("email_responsavel"));
                locais.add(local);
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
        return locais;
    }
}
