/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import com.google.gson.Gson;
import dao.NilaiDao;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Nilai;

/**
 *
 * @author Alghifari Ramadhan
 */
@WebServlet(name = "NilaiCtr", urlPatterns = {"/NilaiCtr"})
public class NilaiCtr extends HttpServlet {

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
            response.setContentType("text/html;charset=UTF-8");
            response.setContentType("application/json");
            String page = request.getParameter("page");
            PrintWriter out = response.getWriter();
            NilaiDao nDao = new NilaiDao();
            Gson gson = new Gson();
            if(page==null){
                List<Nilai> listNilai = nDao.getAllNilai();
                String jsonNilai = gson.toJson(listNilai);
                out.println(jsonNilai);
            }else if("tambah".equals(page)){
                String nis = request.getParameter("nis");
                String idmapel = request.getParameter("idmapel");

                if(nDao.getRecordByNis(nis, idmapel).getNis() != null){
                    response.setContentType("text/html;charset=UTF=8");

                    out.println("NIS: "+nis +" Dengan ID Mapel "+idmapel+" Sudah Terdapat Nilai, OK");
                }else{
                    Nilai n = new Nilai();
                    n.setkdJurusan(request.getParameter("kodejurusan"));
                    n.setkdKelas(request.getParameter("kodekelas"));
                    n.setNis(request.getParameter("nis"));
                    n.setIdMapel(request.getParameter("idmapel"));
                    n.setNilai(request.getParameter("nilaisiswa"));
                    n.setTahun(request.getParameter("tahun"));
                    n.setPredikat(request.getParameter("predikat"));

                    nDao.simpanData(n, page);

                    response.setContentType("text/html;charset=UTF-8");
                    out.println("Data berhasil disimpan, OK");
                }
            }else if(page.equals("tampil")){
                String jsonN = gson.toJson(nDao.getRecordByNis(request.getParameter("nis"), request.getParameter("idmapel")));
                response.setContentType("application/json");
                out.println(jsonN);
            }else if(page.equals("edit")){
                Nilai n = new Nilai();
                n.setkdJurusan(request.getParameter("kodejurusan"));
                n.setkdKelas(request.getParameter("kodekelas"));
                n.setNis(request.getParameter("nis"));
                n.setIdMapel(request.getParameter("idmapel"));
                n.setNilai(request.getParameter("nilaisiswa"));
                n.setTahun(request.getParameter("tahun"));
                n.setPredikat(request.getParameter("predikat"));

                nDao.simpanData(n, page);
                response.setContentType("text/html;charset=UTF-8");
                out.println("Data berhasil disimpan, OK");
            }else if(page.equals("hapus")){
                nDao.hapusData(request.getParameter("nis"), request.getParameter("idmapel"));
                response.setContentType("text/html;charset=UTF-8");
                out.println("Data berhasil dihapus, OK");
            }else if(page.equals("tahun")){
                List<String> tahun = new ArrayList<>();
                for(int i = 2000; i < 2100; i ++){
                    String a = Integer.toString(i);
                    int b = i + 1;
                    tahun.add(a+"/"+b);
                }
                response.setContentType("text/html;charset=UTF-8");
                out.println("bisa");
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
