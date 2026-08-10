/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;
import Model.ConexãoDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class BancoUtils {
    
    public static void TabelaJogadores() throws SQLException {
        Connection conexao = ConexãoDB.getConnection();
        if (conexao != null) {
            String sql = "create table if not exists Jogadores ("
                    + "id int auto_increment not null primary key,"
                    + "NomeJogador varchar(50) not null,"
                    + "VidaFinal int not null"
                    + ");";
            
            try(PreparedStatement pst = conexao.prepareCall(sql)) {
                pst.execute();
                System.out.println("Table 'Jogadores' criada com sucesoo!");
            }
            catch(SQLException e) {
                System.out.println("Erro ao criar tabela 'Jogadores': " +e.getMessage());
            }
            finally {
                try {
                    conexao.close();
                }
                catch (SQLException e) {
                    System.out.println("Erro ao fechar conexão: " +e.getMessage());
                }
            }
        }
    }
    
    
    
    
    
    
    
}
