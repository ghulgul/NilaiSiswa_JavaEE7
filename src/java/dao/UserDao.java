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
import model.Mapel;
import model.User;

/**
 *
 * @author Alghifari Ramadhan
 */
public class UserDao {
    private final Connection conDB;
    private PreparedStatement ps;
    private ResultSet rs;   
    
    public UserDao(){
        conDB = Koneksi.koneksiDB();
    }
    /**
     * @param args the command line arguments
     */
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
    
     public User getRecord(String username, String password){
        User user = new User();
        String sqlSearch = "SELECT * FROM user WHERE username=? and password=?";
        
        try{
            ps = conDB.prepareStatement(sqlSearch);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();
            
            if(rs.next()){
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setLevel(rs.getString("level"));
            }
        }catch(SQLException e){
            System.err.println("ada kesalahan pada getrecord"+e.getMessage());
        }
        return user;
    }
    
    public void simpanData(User user, String page){
        String sqlSimpan = null;
        switch (page) {
            case "edit":
                sqlSimpan = "UPDATE user SET password=?,level=? WHERE username=?";
                break;
            case "tambah":
                sqlSimpan = "INSERT INTO user (password,level,username) VALUES (?,?,?)";
                break;
        }
        try{
            ps = conDB.prepareStatement(sqlSimpan);
            ps.setString(3, user.getUsername());
            ps.setString(1, user.getPassword());
            ps.setString(2, user.getLevel());
            
            ps.executeUpdate();
        }catch(SQLException e){
            System.err.println("Ada kesalahan saat penyimpanan data"+e.getMessage());
        }
    }
    
    public User getRecordByUsername(String username){
        User user = new User();
        String sqlSearch = "SELECT * FROM user WHERE username=?";
        
        try{
            ps = conDB.prepareStatement(sqlSearch);
            ps.setString(1, username);
            rs = ps.executeQuery();
            
            if(rs.next()){
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setLevel(rs.getString("level"));
            }
        }catch(SQLException e){
            System.err.println("ada kesalahan pada getrecord"+e.getMessage());
        }
        return user;
    }
    
    public void hapusData(String username){
        String sqlHapus = "DELETE FROM user WHERE username=?";
        try{
            ps = conDB.prepareStatement(sqlHapus);
            ps.setString(1, username);
            ps.executeUpdate();
        }catch(SQLException e){
            System.err.println("Error "+e.getMessage());
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       UserDao user = new UserDao();
       user.getAllUser();
    }
    
}
