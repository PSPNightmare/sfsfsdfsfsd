/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.sql.*;
import Model.jogador;
import java.sql.PreparedStatement;
import Model.ConexãoDB;
/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Dao {
    
    
    private java.sql.Connection con;
    
     public Dao() throws SQLException {
        con = ConexãoDB.getConnection();
    }
     

    public int InserirAluno(jogador jogador) {
        try {
            String sql = "insert into Jogadores (nome, vida) values (?,?);";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, jogador.getNome());
            pst.setInt(2, jogador.getVida());
            pst.executeUpdate();

            return 1;
        } catch (SQLException e) {
            e.printStackTrace(); // vai aparecer o erro no console do Netbeans
            throw new RuntimeException(e.getMessage()); // vai aparecer o erro em um popup
        }
    }

}
