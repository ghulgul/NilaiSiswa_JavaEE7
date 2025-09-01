/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import com.google.gson.Gson;
import dao.UserDao;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.User;

/**
 *
 * @author Alghifari Ramadhan
 */
@WebServlet(name = "UserCtr", urlPatterns = {"/UserCtr"})
public class UserCtr extends HttpServlet {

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
        UserDao userDao = new UserDao();
        Gson gson = new Gson();
        if(page==null){
            List<User> listUser = userDao.getAllUser();
            String jsonUser = gson.toJson(listUser);
            out.println(jsonUser);
        }else if("tambah".equals(page)){
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String level = request.getParameter("level");
            
            if(userDao.getRecordByUsername(username).getUsername() != null){
                response.setContentType("text/html;charset=UTF=8");
                
                out.println("Username: "+username +"Sudah Terpakai, OK");
            }else{
                User user = new User();
                user.setUsername(request.getParameter("username"));
                user.setPassword(request.getParameter("password"));
                user.setLevel(request.getParameter("level"));
                
                userDao.simpanData(user, page);
                
                response.setContentType("text/html;charset=UTF-8");
                out.println("Data berhasil disimpan, OK");
            }
        }else if(page.equals("tampil")){
            String jsonUser = gson.toJson(userDao.getRecordByUsername(request.getParameter("username")));
            response.setContentType("application/json");
            out.println(jsonUser);
        }else if(page.equals("edit")){
            User user = new User();
            user.setUsername(request.getParameter("username"));
            user.setPassword(request.getParameter("password"));
            user.setLevel(request.getParameter("level"));
            
            userDao.simpanData(user, page);
            response.setContentType("text/html;charset=UTF-8");
            out.println("Data berhasil disimpan, OK");
        }else if(page.equals("hapus")){
            userDao.hapusData(request.getParameter("username"));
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
