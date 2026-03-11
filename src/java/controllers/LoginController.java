package controllers;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.UserDAO;
import dto.UserDTO;

public class LoginController extends HttpServlet {
    
    private static final String ERROR = "login.jsp";
    
    private static final String SUCCESS = "ProductList.jsp"; 
    
    private static final String AD = "AD";
    private static final String US = "US";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String url = ERROR;
        try {
            String userID = request.getParameter("userID");
            String password = request.getParameter("password");
            UserDAO dao = new UserDAO();
            UserDTO loginUser = dao.checkLogin(userID, password);
            
            if (loginUser != null) {
                HttpSession session = request.getSession();
                session.setAttribute("LOGIN_USER", loginUser);
                
                String roleID = loginUser.getRoleID().trim();
                
                if (AD.equals(roleID) || US.equals(roleID)) {
                    url = SUCCESS;
                } else {
                    request.setAttribute("ERROR", "Your role is not supported!");
                }
                
            } else {
                
                request.setAttribute("ERROR", "Incorrect userID or Password");
            }

        } catch (Exception e) {
            log("Error at LoginController: " + e.toString());
        } finally {
            request.getRequestDispatcher(url).forward(request, response);
            
        }
    }

    // ... (Giữ nguyên các hàm doGet, doPost, getServletInfo) ...
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}