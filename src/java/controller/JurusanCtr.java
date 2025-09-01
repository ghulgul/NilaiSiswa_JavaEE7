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
import dao.JurusanDao;
import java.util.List;
import model.Jurusan;

/**
 *
 * @author ThinkPad
 */
@WebServlet(name = "JurusanCtr", urlPatterns = {"/JurusanCtr"})
public class JurusanCtr extends HttpServlet {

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
        JurusanDao jurdao = new JurusanDao();
        Gson gson = new Gson();
        
        if (page == null){
            List<Jurusan> listjurusan = jurdao.getAllJurusan();
            String jsonjurusan = gson.toJson(listjurusan);
            out.println(jsonjurusan);
            
        }else if("tambah".equals(page)){
            String kode = request.getParameter("kode");
            String nama = request.getParameter("nama");
            
            if(jurdao.getRecordByNis(kode).getKode() != null){ 
                response.setContentType("text/html;charset=UTF-8");
                out.println("KODE JURUSAN: "+kode +" "+nama +" sodah terpakai, OK");
            }else{
                Jurusan jur = new Jurusan();
                jur.setKode(request.getParameter("kode"));
                jur.setNama(request.getParameter("nama"));
                jurdao.simpanData(jur, page);
                response.setContentType("text/html;charset=UTF-8");
                out.println("DATA BERASIL DI SIMPAN, OK");
            }
        }else if(page.equals("tampil")){
            String jsonJurusan = gson.toJson(jurdao.getRecordByNis(request.getParameter("kode")));
            response.setContentType("application/json");
            out.println(jsonJurusan);
            Jurusan jur = new Jurusan();
        }else if(page.equals("edit")){
            Jurusan jur = new Jurusan();
            jur.setKode(request.getParameter("kode"));
            jur.setNama(request.getParameter("nama"));
            jurdao.simpanData(jur, page);
            response.setContentType("text/html;charset=UTF-8");
            out.println("Data berhasil disimpan, OK");
            
        }else if(page.equals("hapus")){
            jurdao.hapusdata(request.getParameter("kode"));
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

@WebServlet(name = "JurusanCtr", urlPatterns = {"/JurusanCtr/view"})
public class ViewJurusanCtr extends HttpServlet {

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
        JurusanDao jurdao = new JurusanDao();
        Gson gson = new Gson();
        
        if (page == null){
            List<Jurusan> listjurusan = jurdao.getAllJurusan();
            String jsonjurusan = gson.toJson(listjurusan);
            out.println(jsonjurusan);
            
        }else if("tambah".equals(page)){
            String kode = request.getParameter("kode");
            String nama = request.getParameter("nama");
            
            if(jurdao.getRecordByNis(kode).getKode() != null){ 
                response.setContentType("text/html;charset=UTF-8");
                out.println("KODE JURUSAN: "+kode +" "+nama +" sodah terpakai, OK");
            }else{
                Jurusan jur = new Jurusan();
                jur.setKode(request.getParameter("kode"));
                jur.setNama(request.getParameter("nama"));
                jurdao.simpanData(jur, page);
                response.setContentType("text/html;charset=UTF-8");
                out.println("DATA BERASIL DI SIMPAN, OK");
            }
        }else if(page.equals("tampil")){
            String jsonJurusan = gson.toJson(jurdao.getRecordByNis(request.getParameter("kode")));
            response.setContentType("application/json");
            out.println(jsonJurusan);
            Jurusan jur = new Jurusan();
        }else if(page.equals("edit")){
            Jurusan jur = new Jurusan();
            jur.setKode(request.getParameter("kode"));
            jur.setNama(request.getParameter("nama"));
            jurdao.simpanData(jur, page);
            response.setContentType("text/html;charset=UTF-8");
            out.println("Data berhasil disimpan, OK");
            
        }else if(page.equals("hapus")){
            jurdao.hapusdata(request.getParameter("kode"));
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
