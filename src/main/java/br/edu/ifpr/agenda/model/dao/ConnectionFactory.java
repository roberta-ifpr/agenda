package br.edu.ifpr.agenda.model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//padrao Factory
//padrão singleton
public class ConnectionFactory {
    private static Connection conexao;

    //o construtor é privado
    private ConnectionFactory(){}

    public static Connection getConnection(){
        if (conexao == null){
            String url = "jdbc:mysql://localhost:3306/agenda";
            String user = "root"; 
            String password = "root";
            try {
                conexao = DriverManager.getConnection(url, user, password);
                System.out.println("Conectado ao banco de dados");
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
                //ou 
                //System.out.println(e.getMessage());
            }
        }
        return conexao;
    }

}
