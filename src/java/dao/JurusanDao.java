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
import model.Jurusan;

/**
 *
 * @author ThinkPad
 */
public class JurusanDao {
    private final Connection conDB;
    private PreparedStatement ps;
    private ResultSet rs;
    
    public JurusanDao(){
        conDB = Koneksi.koneksiDB();
    }
    
    public ArrayList<Jurusan> getAllJurusan(){
        ArrayList <Jurusan> listSiswa = new ArrayList<>();
        
        try {
            String Query = "SELECT * FROM jurusan ORDER BY kodejurusan";
            ps = conDB.prepareStatement(Query);
            rs = ps.executeQuery();
            
            while(rs.next()){
                Jurusan jur = new Jurusan();
                
                jur.setKode(rs.getString("kodejurusan"));
                jur.setNama(rs.getString("namajurusan"));
                listSiswa.add(jur);
            }
        } catch (SQLException ex) {
            Logger.getLogger(JurusanDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return listSiswa;
    }
    
    public void simpanData(Jurusan jur, String page){
        String query = null;
        switch (page) {
            case "edit":
                query = "UPDATE jurusan SET namajurusan=? WHERE kodejurusan=?";
                break;
            case "tambah":
                query = "INSERT INTO jurusan (namajurusan,kodejurusan) VALUES (?,?)";
                break;
        }
        try {
            ps = conDB.prepareStatement(query);
            ps.setString(1, jur.getNama());
            ps.setString(2, jur.getKode());

            ps.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(JurusanDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public Jurusan getRecordByNis(String kode){
        Jurusan jur = new Jurusan();
        String query = "SELECT * FROM jurusan WHERE kodejurusan = ?";
        try {
            ps = conDB.prepareStatement(query);
            ps.setString(1, kode);
            rs = ps.executeQuery();
            
            if (rs.next()){
                jur.setKode(rs.getString("kodejurusan"));
                jur.setNama(rs.getString("namajurusan"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(JurusanDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return jur;
    }
    
    public void hapusdata(String nis){
        String sqlhapus = "DELETE FROM jurusan WHERE kodejurusan=?";
        
        try{
            ps = conDB.prepareStatement(sqlhapus);
            ps.setString(1, nis);
            ps.executeUpdate();
        }catch(SQLException e){
            System.out.println("method hapus data error"+e.getMessage());
        }
    }

    
    public static void main(String[] args){
        JurusanDao sisdao = new JurusanDao();
        System.out.println(sisdao.getAllJurusan());
    }
}
