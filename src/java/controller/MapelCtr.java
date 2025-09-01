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
import dao.MapelDao;
import java.util.List;
import model.Mapel;

/**
 *
 * @author ThinkPad
 */
@WebServlet(name = "MapelCtr", urlPatterns = {"/MapelCtr"})
public class MapelCtr extends HttpServlet {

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
        MapelDao mapeldao = new MapelDao();
        Gson gson = new Gson();
        
        if (page == null){
            List<Mapel> listmapel = mapeldao.getAllMapel();
            String jsonmapel = gson.toJson(listmapel);
            out.println(jsonmapel);
            
        }else if("tambah".equals(page)){
            String id = request.getParameter("id");
            String nama = request.getParameter("nama");
            
            if(mapeldao.getRecordById(id).getId() != null){ 
                response.setContentType("text/html;charset=UTF-8");
                out.println("ID Mapel: "+id +" "+nama +" sodah terpakai, OK");
            }else{
                Mapel mapel = new Mapel();
                mapel.setId(request.getParameter("id"));
                mapel.setNama(request.getParameter("nama"));
                mapeldao.simpanData(mapel, page);
                response.setContentType("text/html;charset=UTF-8");
                out.println("DATA BERASIL DI SIMPAN, OK");
            }
        }else if(page.equals("tampil")){
            String jsonJurusan = gson.toJson(mapeldao.getRecordById(request.getParameter("id")));
            response.setContentType("application/json");
            out.println(jsonJurusan);
            Mapel mapel = new Mapel();
        }else if(page.equals("edit")){
            Mapel mapel = new Mapel();
            mapel.setId(request.getParameter("id"));
            mapel.setNama(request.getParameter("nama"));
            mapeldao.simpanData(mapel, page);
            response.setContentType("text/html;charset=UTF-8");
            out.println("Data berhasil disimpan, OK");
            
        }else if(page.equals("hapus")){
            mapeldao.hapusdata(request.getParameter("id"));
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
