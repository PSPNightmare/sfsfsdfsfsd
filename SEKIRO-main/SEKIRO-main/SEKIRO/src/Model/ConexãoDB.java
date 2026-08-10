/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import com.sun.jdi.connect.spi.Connection;
import java.sql.*;
/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class ConexãoDB {
      
    public static Connection getConnection() throws SQLException{
        String url = "jdbc:mysql://localhost:3306/Projeto_Sekiro";
        String user = "root";
        String password = "root";
        
        return (Connection) DriverManager.getConnection(url,user,password);
        
    }
}
