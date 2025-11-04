package br.edu.ifpr.agenda.model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import br.edu.ifpr.agenda.model.Contato;

public class ContatoDAO {
    public void insert(Contato contato) {
        Connection con = ConnectionFactory.getConnection();
        try {
            String sql = "insert into contatos(nome, celular,email) values (?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, contato.getNome());
            pst.setString(2, contato.getCelular());
            pst.setString(3,contato.getEmail());
            pst.executeUpdate();
            System.out.println("Contato salvo com sucesso!!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    public void update(Contato contato) {
        Connection con = ConnectionFactory.getConnection();
        try {
            String sql = "update contatos set nome=?, celular=?, email=? where id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, contato.getNome());
            pst.setString(2, contato.getCelular());
            pst.setString(3, contato.getEmail());
            pst.setInt(4, contato.getId());
            pst.executeUpdate();
            System.out.println("Contato atualizado com sucesso!!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void delete(int id) {
        Connection con = ConnectionFactory.getConnection();
        try {
            String sql = "delete from contatos where id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("Contato excluído com sucesso!!");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public ArrayList<Contato> select() {
        Connection con = ConnectionFactory.getConnection();
        ArrayList<Contato> contatos = new ArrayList<>();
        try {
            String sql = "select * from contatos";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                Contato contato = new Contato();
                contato.setId(rs.getInt("id"));
                contato.setNome(rs.getString("nome"));
                contato.setCelular(rs.getString("celular"));
                contato.setEmail(rs.getString("email"));
                contatos.add(contato);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return contatos;
    }
}
