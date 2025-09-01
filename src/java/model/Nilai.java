/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author Alghifari Ramadhan
 */
public class Nilai {
    private String kodejurusan,kodekelas,nis, idmapel,nilaisiswa,tahun,predikat;
     
    public String getkdJurusan() {
        return kodejurusan;
    }
    
     public void setkdJurusan(String kdjurusan) {
        this.kodejurusan = kdjurusan;
    }
    
    public String getkdKelas() {
        return kodekelas;
    }

    public void setkdKelas(String kodekelas) {
        this.kodekelas = kodekelas;
    }

    public String getNis() {
        return nis;
    }

    public void setNis(String nis) {
        this.nis = nis;
    }
    
     public String getIdMapel() {
        return idmapel;
    }

    public void setIdMapel(String idmapel) {
        this.idmapel= idmapel;
    }
    
     public String getNilai() {
        return nilaisiswa;
    }

    public void setNilai(String nilai) {
        this.nilaisiswa = nilai;
    }
    
     public String getTahun() {
        return tahun;
    }

    public void setTahun(String tahun) {
        this.tahun= tahun;
    }
    
     public String getPredikat() {
        return predikat;
    }

    public void setPredikat(String predikat) {
        this.predikat = predikat;
    }
}
