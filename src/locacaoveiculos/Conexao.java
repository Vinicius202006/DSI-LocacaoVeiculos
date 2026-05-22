/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package locacaoveiculos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {
    public Connection con = null;
    public Statement stmt = null;
    public ResultSet resultSet = null;

    private final String servidor = "jdbc:mysql://127.0.0.1:3308/db_LocadoraVeiculos"; // Servidor do db
    private final String usuario = "root";
    private final String senha = "";
    private final String driver = "com.mysql.cj.jdbc.Driver";

    public Connection openConnection() {
        try{
            Class.forName(driver);

            con = DriverManager.getConnection(servidor, usuario, senha);
            stmt = con.createStatement();

            System.out.println("Conexão aberta com sucesso!");
        } catch ( ClassNotFoundException | SQLException e ) {
            System.out.println("Erro ao acessar Banco de dados, verifique! " + e.getMessage());
        }
        return con;
    }


    public void closeConnection() {
        try{
            if (con == null) {
                return;
            }
            con.close();

            System.out.println("Conexão finalizada com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao encerrar conexão, verifique! " + e.getMessage());
        }
    }
}
