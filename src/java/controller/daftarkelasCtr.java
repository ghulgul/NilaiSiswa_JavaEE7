/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import com.google.gson.Gson;
import dao.DaftarKelasDao;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.daftarkelas;

/**
 *
 * @author Lenovo
 */
@WebServlet(name = "daftarkelasCtr", urlPatterns = {"/daftarkelasCtr"})
public class daftarkelasCtr extends HttpServlet {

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
        String page = request.getParameter("page");
        PrintWriter out = response.getWriter();
        DaftarKelasDao kelasdao = new DaftarKelasDao();
        Gson gson = new Gson();
        
        if(page == null){
                List <daftarkelas> listkelas = kelasdao.getAlldaftarkelas();
                String jsonkelas = gson.toJson(listkelas);
                out.println(jsonkelas);
            }
        else if("tambah".equals(page)){ 
            String nis = request.getParameter("nis");
            String kode = request.getParameter("kode");
            
            if(kelasdao.getRecordbykodekel(nis).getKodekelas()!= null){
                response.setContentType("text/html;charset=UTF-8");
                out.println("NIS: " +nis + "Sudah Ada Dikelas" + kode);
            }
            else{
                daftarkelas kel = new daftarkelas();
                kel.setNis(request.getParameter("nis"));
                kel.setKodekelas(request.getParameter("kodekelas"));
                kel.setTahunmapel(request.getParameter("tahun"));
                
                kelasdao.simpandata(kel, page);
                
                response.setContentType("text/html;charse-UTF-8");
                out.println("Data berhasil disimpan, OK");
                
            }
        }
        else if(page.equals("tampil")){
            String jsonkelas = gson.toJson(kelasdao.getRecordbykodekel(request.getParameter("nis")));
            response.setContentType("application/json");
            out.println(jsonkelas);
        }
        else if(page.equals("edit")){
            daftarkelas kel = new daftarkelas();
            kel.setNis(request.getParameter("nis"));
            kel.setKodekelas(request.getParameter("kodekelas"));
            kel.setTahunmapel(request.getParameter("tahun"));
            
            kelasdao.simpandata(kel, page);
            response.setContentType("text/html;charset=UTF-8");
            out.println("Data berhasil disimpan, OK");
        }
        else if(page.equals("hapus")){
            kelasdao.hapusdata(request.getParameter("nis"));
            response.setContentType("text/html;charset=UTF-8");
            out.println("Data berhasil dihapus, OK");
        }
        else if(page.equals("nis")){
            ArrayList<ArrayList <String>> listkelas = kelasdao.getAllsiswa();
                String jsonkelas = gson.toJson(listkelas);
                response.setContentType("application/json");
                out.println(jsonkelas);  
        }
        else if(page.equals("kodekelas")){
            ArrayList<ArrayList <String>> listkelas = kelasdao.getAllkelas();
                String jsonkelas = gson.toJson(listkelas);
                response.setContentType("application/json");
                out.println(jsonkelas);  
        }
        else if(page.equals("nilai")){
            ArrayList<ArrayList <String>> listkelas = kelasdao.getAlldakelas(request.getParameter("kodekelas"));
                String jsonkelas = gson.toJson(listkelas);
                response.setContentType("application/json");
                out.println(jsonkelas);  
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


