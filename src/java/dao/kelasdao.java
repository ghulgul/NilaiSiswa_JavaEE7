/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

    import connection.Koneksi;
    import java.sql.Connection;
    import java.sql.PreparedStatement;;
    import java.sql.ResultSet;
    import java.sql.SQLException;
    import java.util.ArrayList;
    import model.kelas;
/**
 *
 * @author Lenovo
 */
public class kelasdao {

    private final Connection conDB;
    private PreparedStatement ps;
    private ResultSet rs;
    
    public kelasdao(){
        conDB = Koneksi.koneksiDB();
    }
    
    public ArrayList <kelas> getAllkelas(){
        ArrayList <kelas> listkelas = new ArrayList<>();
        try{
            String sqlAllkelas = "SELECT * FROM kelas ORDER BY kodejurusan";
            ps = conDB.prepareStatement(sqlAllkelas);
            rs = ps.executeQuery();
            
            while(rs.next()){                                                                                           
                kelas kel = new kelas();
                kel.setKode(rs.getString("kodejurusan"));
                kel.setKodekelas(rs.getString("kodekelas"));
                kel.setNamakelas(rs.getString("namakelas"));
                listkelas.add(kel);
            }
        }
        catch(SQLException e){
            System.out.println("method arraylist error" +e.getMessage());
        }
        return listkelas;
    }
    
    public ArrayList <String> getAllJurusan(){
        ArrayList <String> listkelas = new ArrayList<>();
        try{
            String sqlAllkelas = "SELECT * FROM Jurusan ORDER BY kodejurusan";
            ps = conDB.prepareStatement(sqlAllkelas);
            rs = ps.executeQuery();
            
            while(rs.next()){
                listkelas.add(rs.getString("kodejurusan"));
            }
        }
        catch(SQLException e){
            System.out.println("method arraylist error" +e.getMessage());
        }
        return listkelas;
    }
    
    public ArrayList<ArrayList <String>> getAllJurusan1(String kodejurusan){
        ArrayList<ArrayList <String>> listjur = new ArrayList<>();
        try{
            String sqlAllkelas = "SELECT * FROM kelas WHERE kodejurusan=?";
            ps = conDB.prepareStatement(sqlAllkelas);
            ps.setString(1, kodejurusan);
            rs = ps.executeQuery();
            
            while(rs.next()){
                ArrayList <String> jur = new ArrayList<>();
                jur.add(rs.getString("kodekelas"));
                jur.add(rs.getString("namakelas"));
                listjur.add(jur);
            }
        }
        catch(SQLException e){
            System.out.println("method arraylist error" +e.getMessage());
        }
        return listjur;
    }
    
    public void simpandata(kelas kel, String page){
        
        String sqlSimpan = null;
        if(page.equals("edit")){
            sqlSimpan = "UPDATE kelas SET kodejurusan=?, namakelas=? WHERE kodekelas=?";
        }
        else if(page.equals("tambah")){
            sqlSimpan = "INSERT INTO kelas (kodejurusan, namakelas, kodekelas)"
                        + "VALUES (?,?,?)";
        }
        try{
            ps = conDB.prepareStatement(sqlSimpan);
            ps.setString(1, kel.getKode());
            ps.setString(3, kel.getKodekelas());
            ps.setString(2, kel.getNamakelas());
            ps.executeUpdate();
        }catch(SQLException e){
            System.out.println("sistem data error"+e.getMessage());
        }
    }
    
    public void hapusdata(String kodekelas){
        String sqlhapus = "DELETE FROM kelas WHERE kodekelas=?";
        
        try{
            ps = conDB.prepareStatement(sqlhapus);
            ps.setString(1, kodekelas);
            ps.executeUpdate();
        }catch(SQLException e){
            System.out.println("method hapus data error"+e.getMessage());
        }
    }
    
    public kelas getRecordbykodekel(String kodekelas){
        kelas kel = new kelas();
        String sqlSearch = "SELECT * FROM kelas WHERE kodekelas=?";
        
        try{
            ps = conDB.prepareStatement(sqlSearch);
            ps.setString(1, kodekelas);
            rs = ps.executeQuery();
            if(rs.next()){
                kel.setKode(rs.getString("kodejurusan"));
                kel.setKodekelas(rs.getString("kodekelas"));
                kel.setNamakelas(rs.getString("namakelas"));
            }
        }
        catch(SQLException e){
            System.out.println("getRecord by kode ada kesalahan");
        }
        return kel;
    }
    
    public kelas getRecordbykodeJur(String kodeJurusan){
        kelas kel = new kelas();
        String sqlSearch = "SELECT * FROM kelas WHERE kodejurusan=?";
        
        try{
            ps = conDB.prepareStatement(sqlSearch);
            ps.setString(1, kodeJurusan);
            rs = ps.executeQuery();
            if(rs.next()){
                kel.setKode(rs.getString("kodejurusan"));
                kel.setKodekelas(rs.getString("kodekelas"));
                kel.setNamakelas(rs.getString("namakelas"));
            }
        }
        catch(SQLException e){
            System.out.println("getRecord by kode ada kesalahan");
        }
        return kel;
    }
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
    }
}
