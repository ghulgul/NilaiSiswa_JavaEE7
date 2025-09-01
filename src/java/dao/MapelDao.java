/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;
// dari pacage connection
import connection.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
//dari package model
import model.Mapel;

/**
 *
 * @author ThinkPad
 */
public class MapelDao {
    private final Connection conDB;
    private PreparedStatement ps;
    private ResultSet rs;
    
    public MapelDao(){
        conDB = Koneksi.koneksiDB();
    }
    
    public ArrayList<Mapel> getAllMapel(){
        ArrayList <Mapel> listSiswa = new ArrayList<>();
        
        try {
            String Query = "SELECT * FROM mapel ORDER BY idmapel";
            ps = conDB.prepareStatement(Query);
            rs = ps.executeQuery();
            
            while(rs.next()){
                Mapel mapel = new Mapel();
                
                mapel.setId(rs.getString("idmapel"));
                mapel.setNama(rs.getString("namamapel"));
                listSiswa.add(mapel);
            }
        } catch (SQLException ex) {
            Logger.getLogger(MapelDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return listSiswa;
    }
    
    public void simpanData(Mapel mapel, String page){
        String query = null;
        switch (page) {
            case "edit":
                query = "UPDATE mapel SET namamapel=? WHERE idmapel=?";
                break;
            case "tambah":
                query = "INSERT INTO mapel (namamapel,idmapel) VALUES (?,?)";
                break;
        }
        try {
            ps = conDB.prepareStatement(query);
            ps.setString(1, mapel.getNama());
            ps.setString(2, mapel.getId());

            ps.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(MapelDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public Mapel getRecordById(String kode){
        Mapel mapel= new Mapel();
        String query = "SELECT * FROM mapel WHERE idmapel = ?";
        try {
            ps = conDB.prepareStatement(query);
            ps.setString(1, kode);
            rs = ps.executeQuery();
            
            if (rs.next()){
                mapel.setId(rs.getString("idmapel"));
                mapel.setNama(rs.getString("namamapel"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(MapelDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return mapel;
    }
    
    public void hapusdata(String nis){
        String sqlhapus = "DELETE FROM mapel WHERE idmapel=?";
        
        try{
            ps = conDB.prepareStatement(sqlhapus);
            ps.setString(1, nis);
            ps.executeUpdate();
        }catch(SQLException e){
            System.out.println("method hapus data error"+e.getMessage());
        }
    }

    
    public static void main(String[] args){
    }
}
