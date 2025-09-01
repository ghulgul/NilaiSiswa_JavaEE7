/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import connection.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.User;

/**
 *
 * @author Alghifari Ramadhan
 */
public class LoginDao {
    private final Connection conDB;
    private PreparedStatement ps;
    private ResultSet rs;   
    
    public LoginDao(){
        conDB = Koneksi.koneksiDB();
    }
    
    public ArrayList <User> getAllUser(){
        ArrayList<User> listUser = new ArrayList<>();
        try{
            String sql = "SELECT * FROM user ORDER BY username";
            ps = conDB.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while(rs.next()){
                User user = new User();
                
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setLevel(rs.getString("level"));
                
                listUser.add(user);
            }
        }catch(SQLException e){
            System.err.println("Error"+e.getMessage());
        }
        return listUser;
    }
    
    public User getLoginByUsername (String username, String password) 
    {
        User us = new User();
        String sqlSearch = "SELECT * FROM user WHERE username=? AND password=?";
        try
        {
            ps = conDB.prepareStatement(sqlSearch);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();
            if(rs.next()) 
            {
                us.setUsername(rs.getString("username"));
                us.setPassword(rs.getString("password"));
                us.setLevel(rs.getString("level"));
            }
        }
        catch (SQLException e) 
        {
            System.out.println("getRecord by nis ada kesalahan"+e.getMessage());
        }
        System.out.println(us.getUsername());
        return us;
        
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
