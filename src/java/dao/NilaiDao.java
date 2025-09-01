/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;
import java.sql.*;
import connection.Koneksi;
import java.util.ArrayList;
import model.daftarkelas;
import model.Nilai;
/**
 *
 * @author Alghifari Ramadhan
 */
public class NilaiDao {
    private final Connection conDB;
    private PreparedStatement ps;
    private ResultSet rs;
    
    public NilaiDao(){
        conDB = Koneksi.koneksiDB();
    }
    
     public ArrayList <Nilai> getAllNilai(){
        ArrayList<Nilai> listNilai = new ArrayList<>();
        try{
            String sql = "SELECT * FROM nilai ORDER BY nis";
            ps = conDB.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while(rs.next()){
                Nilai n = new Nilai();
                
                n.setkdJurusan(rs.getString("kodejurusan"));
                n.setkdKelas(rs.getString("kodekelas"));
                n.setNis(rs.getString("nis"));
                n.setIdMapel(rs.getString("idmapel"));
                n.setNilai(rs.getString("nilaisiswa"));
                n.setTahun(rs.getString("tahunmapel"));
                n.setPredikat(rs.getString("predikat"));
                
                listNilai.add(n);
            }
        }catch(SQLException e){
            System.err.println("Error"+e.getMessage());
        }
        return listNilai;
    }
    
     public void simpanData(Nilai n, String page){
        String sqlSimpan = null;
        switch (page) {
            case "edit":
                sqlSimpan = "UPDATE nilai SET kodejurusan=?, kodekelas=?,idmapel=?,nilaisiswa=?,tahunmapel=?,predikat=? WHERE nis=?";
                break;
            case "tambah":
                sqlSimpan = "INSERT INTO nilai (kodejurusan,kodekelas,idmapel,nilaisiswa,tahunmapel,predikat,nis) VALUES (?,?,?,?,?,?,?)";
                break;
        }
        try{
            ps = conDB.prepareStatement(sqlSimpan);
            ps.setString(1, n.getkdJurusan());
            ps.setString(2, n.getkdKelas());
            ps.setString(3, n.getIdMapel());
            ps.setString(4, n.getNilai());
            ps.setString(5, n.getTahun());
            ps.setString(6, n.getPredikat());
            ps.setString(7, n.getNis());
            
            ps.executeUpdate();
        }catch(SQLException e){
            System.err.println("Ada kesalahan saat penyimpanan data"+e.getMessage());
        }
    }
     
     public Nilai getRecordByNis(String nis, String idmapel){
        Nilai n = new Nilai();
        String sqlSearch = "SELECT * FROM nilai WHERE nis=? AND idmapel = ?";
        
        try{
            ps = conDB.prepareStatement(sqlSearch);
            ps.setString(1, nis);
            ps.setString(2, idmapel);
            rs = ps.executeQuery();
            
            if(rs.next()){
                n.setkdJurusan(rs.getString("kodejurusan"));
                n.setkdKelas(rs.getString("kodekelas"));
                n.setNis(rs.getString("nis"));
                n.setIdMapel(rs.getString("idmapel"));
                n.setNilai(rs.getString("nilaisiswa"));
                n.setTahun(rs.getString("tahunmapel"));
                n.setPredikat(rs.getString("predikat"));
            }
        }catch(SQLException e){
            System.err.println("ada kesalahan pada getrecord"+e.getMessage());
        }
        return n;
    }
     
     public void hapusData(String nis, String idmapel){
        String sqlHapus = "DELETE FROM nilai WHERE nis=? AND idmapel = ?";
        try{
            ps = conDB.prepareStatement(sqlHapus);
            ps.setString(1, nis);
            ps.setString(2, idmapel);
            ps.executeUpdate();
        }catch(SQLException e){
            System.err.println("Error "+e.getMessage());
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
