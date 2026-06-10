/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;
import java.sql.*;

/**
 *
 * @author user
 */
public class Koneksi {
   public static Connection getConnection(){
       Connection conn = null;
       try{
           String url = "jdbc:mysql://localhost:3306/db_rafarel_hotel";
           String user = "root";
           String password = "";
           conn = DriverManager.getConnection(url, user, password);
           
           System.out.println("Koneksi Berhasil ke Database");
           
       } catch (SQLException e) {
           System.out.println("Koneksi Gagal: " + e.getMessage());
       }
      return conn; 
   } 
}
