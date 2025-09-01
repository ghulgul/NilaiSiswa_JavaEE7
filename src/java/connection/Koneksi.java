/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package connection;

import java.sql.Connection;
import com.mysql.jdbc.jdbc2.optional.MysqlDataSource;
import java.sql.SQLException;

public class Koneksi {
    private static Connection conDB;
    
    public static Connection koneksiDB()
    {
        if(conDB == null){
            MysqlDataSource data = new MysqlDataSource();
            data.setDatabaseName("dbNilai");
            data.setUser("root");
            data.setPassword("");
            try{
                conDB = data.getConnection();
                System.out.println("koneksi berhasil");
               
            }catch(SQLException e) {
               System.out.println("Koneksi gagal, " + e.getMessage());
           }
        }
           
        return conDB;
    }
    public static void main(String[] args) {
        koneksiDB();
    }
    
}
