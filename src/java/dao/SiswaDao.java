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
import model.Siswa;

/**
 *
 * @author ThinkPad
 */
public class SiswaDao {
    private final Connection conDB;
    private PreparedStatement ps;
    private ResultSet rs;
    
    public SiswaDao(){
        conDB = Koneksi.koneksiDB();
    }
    
    public ArrayList<Siswa> getAllSiswa(){
        ArrayList <Siswa> listSiswa = new ArrayList<>();
        
        try {
            String Query = "SELECT * FROM siswa ORDER BY nis";
            ps = conDB.prepareStatement(Query);
            rs = ps.executeQuery();
            
            while(rs.next()){
                Siswa sis = new Siswa();
                
                sis.setNis(rs.getString("nis"));
                sis.setNama(rs.getString("nama"));
                if (rs.getString("jenkel")!= null) {
                    if(rs.getString("jenkel").equals("L")){
                        sis.setJenkel("Laki-Laki");
                    }else{
                        sis.setJenkel("Perempuan");
                    }
                }else{
                    sis.setJenkel(" ");
                }
                if (rs.getString("alamat") != null) {
                    sis.setAlamat(rs.getString("alamat"));
                }else{
                    sis.setAlamat("");
                }
                sis.setTelepon(rs.getString("telepon"));
                
                listSiswa.add(sis);
            }
        } catch (SQLException ex) {
            Logger.getLogger(SiswaDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return listSiswa;
    }
    
    public void simpanData(Siswa sis, String page){
        String query = null;
        switch (page) {
            case "edit":
                query = "UPDATE siswa SET nama=?, jenkel=?, telepon=?, alamat=? WHERE nis=?";
                break;
            case "tambah":
                query = "INSERT INTO siswa (nama, jenkel, telepon, alamat, nis) VALUES (?,?,?,?,?)";
                break;
        }
        try {
            ps = conDB.prepareStatement(query);
            ps.setString(1, sis.getNama());    
            if(sis.getJenkel().equals("")) ps.setString(2, null);
            else ps.setString(2, sis.getJenkel());
            
            if(sis.getTelepon().equals("")) ps.setString(3, null);
            else ps.setString(3, sis.getTelepon());
            
            if(sis.getAlamat().equals("")) ps.setString(4, null);
            else ps.setString(4, sis.getAlamat());
            
            ps.setString(5, sis.getNis());

            ps.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(SiswaDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public Siswa getRecordByNis(String nis){
        Siswa sis = new Siswa();
        String query = "SELECT * FROM siswa WHERE nis = ?";
        try {
            ps = conDB.prepareStatement(query);
            ps.setString(1, nis);
            rs = ps.executeQuery();
            
            if (rs.next()){
                sis.setNis(rs.getString("nis"));
                sis.setNama(rs.getString("nama"));
                sis.setJenkel(rs.getString("jenkel"));
                sis.setTelepon(rs.getString("telepon"));
                sis.setAlamat(rs.getString("alamat"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(SiswaDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return sis;
    }
    
    public void hapusdata(String nis){
        String sqlhapus = "DELETE FROM siswa WHERE nis=?";
        
        try{
            ps = conDB.prepareStatement(sqlhapus);
            ps.setString(1, nis);
            ps.executeUpdate();
        }catch(SQLException e){
            System.out.println("method hapus data error"+e.getMessage());
        }
    }

    
    public static void main(String[] args){
        SiswaDao sisdao = new SiswaDao();
        System.out.println(sisdao.getAllSiswa());
    }
}
