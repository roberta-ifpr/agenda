package br.edu.ifpr.agenda.model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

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
}
