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
    import model.daftarkelas;
/**
 *
 * @author Lenovo
 */
public class DaftarKelasDao {

    private final Connection conDB;
    private PreparedStatement ps;
    private ResultSet rs;
    
    public DaftarKelasDao(){
        conDB = Koneksi.koneksiDB();
    }
    
    public ArrayList <daftarkelas> getAlldaftarkelas(){
        ArrayList <daftarkelas> listkelas = new ArrayList<>();
        try{
            String sqlAllkelas = "SELECT * FROM daftarkelas INNER JOIN siswa ON daftarkelas.nis = siswa.nis INNER JOIN kelas ON daftarkelas.kodekelas=kelas.kodekelas ORDER BY daftarkelas.nis";
            ps = conDB.prepareStatement(sqlAllkelas);
            rs = ps.executeQuery();
            
            while(rs.next()){                                                                                           
                daftarkelas kel = new daftarkelas();
                kel.setNis(rs.getString("nis"));
                kel.setNama(rs.getString("nama"));
                kel.setKodekelas(rs.getString("kodekelas"));
                kel.setNamakelas(rs.getString("namakelas"));
                kel.setTahunmapel(rs.getString("tahunmapel"));
                listkelas.add(kel);
            }
        }
        catch(SQLException e){
            System.out.println("method arraylist error" +e.getMessage());
        }
        return listkelas;
    }
    
    public ArrayList<ArrayList <String>> getAllsiswa(){
        ArrayList<ArrayList <String>> listkelas = new ArrayList<>();
        try{
            String sqlAllkelas = "SELECT * FROM siswa ORDER BY nis";
            ps = conDB.prepareStatement(sqlAllkelas);
            rs = ps.executeQuery();
            
            while(rs.next()){
                ArrayList <String> kelas = new ArrayList<>();
                kelas.add(rs.getString("nis"));
                kelas.add(rs.getString("nama"));
                listkelas.add(kelas);
            }
            
        }
        catch(SQLException e){
            System.out.println("method arraylist error" +e.getMessage());
        }
        return listkelas;
    }
    public ArrayList<ArrayList <String>> getAllkelas(){
        ArrayList<ArrayList <String>> listkelas = new ArrayList<>();
        try{
            String sqlAllkelas = "SELECT * FROM kelas ORDER BY kodekelas";
            ps = conDB.prepareStatement(sqlAllkelas);
            rs = ps.executeQuery();
            
            while(rs.next()){
                ArrayList <String> kelas = new ArrayList<>();
                kelas.add(rs.getString("kodekelas"));
                kelas.add(rs.getString("namakelas"));
                listkelas.add(kelas);
            }
            
        }
        catch(SQLException e){
            System.out.println("method arraylist error" +e.getMessage());
        }
        return listkelas;
    }
    
     public ArrayList<ArrayList <String>> getAlldakelas(String kodekelas){
        ArrayList<ArrayList <String>> listkelas = new ArrayList<>();
        try{
            String sqlAllkelas = "SELECT * FROM daftarkelas INNER JOIN siswa ON daftarkelas.nis = siswa.nis WHERE kodekelas = ?";
            ps = conDB.prepareStatement(sqlAllkelas);
            ps.setString(1, kodekelas);
            rs = ps.executeQuery();
            
            while(rs.next()){
                ArrayList <String> kelas = new ArrayList<>();
                kelas.add(rs.getString("nis"));
                kelas.add(rs.getString("nama"));
                listkelas.add(kelas);
            }
            
        }
        catch(SQLException e){
            System.out.println("method arraylist error" +e.getMessage());
        }
        return listkelas;
    }
    
    public void simpandata(daftarkelas kel, String page){
        
        String sqlSimpan = null;
        if(page.equals("edit")){
            sqlSimpan = "UPDATE daftarkelas SET kodekelas=?, tahunmapel=? WHERE nis=?";
        }
        else if(page.equals("tambah")){
            sqlSimpan = "INSERT INTO daftarkelas (kodekelas,tahunmapel,nis)"
                        + "VALUES (?,?,?)";
        }
        try{
            ps = conDB.prepareStatement(sqlSimpan);
            ps.setString(3, kel.getNis());
            ps.setString(1, kel.getKodekelas());
            ps.setString(2, kel.getTahunmapel());
            ps.executeUpdate();
        }catch(SQLException e){
            System.out.println("sistem data error"+e.getMessage());
        }
    }
    
    public void hapusdata(String kodekelas){
        String sqlhapus = "DELETE FROM daftarkelas WHERE nis=?";
        
        try{
            ps = conDB.prepareStatement(sqlhapus);
            ps.setString(1, kodekelas);
            ps.executeUpdate();
        }catch(SQLException e){
            System.out.println("method hapus data error"+e.getMessage());
        }
    }
    
    public daftarkelas getRecordbykodekel(String nis){
        daftarkelas kel = new daftarkelas();
        String sqlSearch = "SELECT * FROM daftarkelas WHERE nis=?";
        
        try{
            ps = conDB.prepareStatement(sqlSearch);
            ps.setString(1, nis);
            rs = ps.executeQuery();
            if(rs.next()){
                kel.setNis(rs.getString("nis"));
                kel.setKodekelas(rs.getString("kodekelas"));
                kel.setTahunmapel(rs.getString("tahunmapel"));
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
