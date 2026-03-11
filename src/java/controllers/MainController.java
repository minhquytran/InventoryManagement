/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
/**
 *
 * @author quyt2
 */
public class MainController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    
    private static final String LOGIN = "Login";
    private static final String LOGIN_CONTROLLER = "LoginController";
    private static final String REGISTER = "Register";
    private static final String REGISTER_CONTROLLER = "RegisterController";
    private static final String LIST_PRODUCT = "Search";
    private static final String LIST_PRODUCT_CONTROLLER="ListProductController";
    private static final String LOGOUT = "Logout";
    private static final String LOGOUT_CONTROLLER = "LogoutController";
    private static final String UPDATE_PRODUCT = "UpdateProduct";
    private static final String UPDATE_PRODUCT_CONTROLLER = "UpdateProductController";
    private static final String EDIT = "Edit"; 
    private static final String EDIT_CONTROLLER = "EditProductController";
    private static final String DELETE_PRODUCT = "Delete";
    private static final String DELETE_PRODUCT_CONTROLLER="DeleteProductController";
    private static final String INSERT_PRODUCT= "Insert";
    private static final String INSERT_PRODUCT_CONTROLLER="InsertProductController";
    private static final String FORM_INSERT_PRODUCT="FormInsertProduct";
    private static final String FORM_INSERT_PRODUCT_JSP ="FormInsertProduct.jsp";
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = "login.jsp";
        try {
            String action = request.getParameter("action");
            if (LOGIN.equals(action)) {
                url = LOGIN_CONTROLLER;
            } else if (REGISTER.equals(action)) {
                url = REGISTER_CONTROLLER;
            } else if(LOGOUT.equals(action)){
                url= LOGOUT_CONTROLLER;
            }
            else if (LIST_PRODUCT.equals(action)) {
                url = LIST_PRODUCT_CONTROLLER;
            }
            else if(UPDATE_PRODUCT.equals(action)){
                url = UPDATE_PRODUCT_CONTROLLER;
            }else if (EDIT.equals(action)) {
                url = EDIT_CONTROLLER;
            }
            else if(DELETE_PRODUCT.equals(action)){
                url = DELETE_PRODUCT_CONTROLLER;
            }
            else if(FORM_INSERT_PRODUCT.equals(action)){
                url = FORM_INSERT_PRODUCT_JSP;
            }
            else if(INSERT_PRODUCT.equals(action)){
                url = INSERT_PRODUCT_CONTROLLER;
            }
            else {
                request.setAttribute("ERROR", "Your action not support");
            } 
            
        } catch (Exception e) {
            log("Error at MainController: " + e.toString());
        } finally {
            request.getRequestDispatcher(url).forward(request, response);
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
