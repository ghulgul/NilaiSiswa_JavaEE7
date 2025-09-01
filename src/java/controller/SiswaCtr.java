/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;
import dao.SiswaDao;
import java.util.List;
import model.Siswa;

/**
 *
 * @author ThinkPad
 */
@WebServlet(name = "SiswaCtr", urlPatterns = {"/SiswaCtr"})
public class SiswaCtr extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        String  page = request.getParameter("page");
        PrintWriter out = response.getWriter();
        SiswaDao sisdao = new SiswaDao();
        Gson gson = new Gson();
        
        if (page == null){
            List<Siswa> listSiswa = sisdao.getAllSiswa();
            
            String jsonSiswa = gson.toJson(listSiswa);
            
            out.println(jsonSiswa);
        }else if("tambah".equals(page)){
            String nis = request.getParameter("nis");
            String nama = request.getParameter("nama");
            
            if(sisdao.getRecordByNis(nis).getNis() != null){ 
                response.setContentType("text/html;charset=UTF-8");
                out.println("NIS: "+nis +" "+nama +" sodah terpakai, OK");
            }else{
                Siswa sis = new Siswa();
                sis.setNis(request.getParameter("nis"));
                sis.setNama(request.getParameter("nama"));
                sis.setJenkel(request.getParameter("jenkel"));
                sis.setTelepon(request.getParameter("telepon"));
                sis.setAlamat(request.getParameter("alamat"));
                
                sisdao.simpanData(sis, page);
                response.setContentType("text/html;charset=UTF-8");
                out.println("DATA BERASIL DI SIMPAN, OK");
            }
        }else if(page.equals("tampil")){
            String jsonSiswa = gson.toJson(sisdao.getRecordByNis(request.getParameter("nis")));
            response.setContentType("application/json");
            out.println(jsonSiswa);
            
        }else if(page.equals("edit")){
            Siswa sis = new Siswa();
            sis.setNis(request.getParameter("nis"));
            sis.setNama(request.getParameter("nama"));
            sis.setJenkel(request.getParameter("jenkel"));
            sis.setTelepon(request.getParameter("telepon"));
            sis.setAlamat(request.getParameter("alamat"));
            sisdao.simpanData(sis, page);
            response.setContentType("text/html;charset=UTF-8");
            out.println("Data berhasil disimpan, OK");
            
        }else if(page.equals("hapus")){
            sisdao.hapusdata(request.getParameter("nis"));
            response.setContentType("text/html;charset=UTF-8");
            out.println("Data berhasil dihapus, OK");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
