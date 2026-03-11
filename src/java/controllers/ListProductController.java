/*
 * ListProductController.java
 */
package controllers;

import dao.ProductDAO;
import dto.ProductDTO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListProductController extends HttpServlet {

    private static final String ERROR = "ProductList.jsp"; 
    private static final String SUCCESS = "ProductList.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        String url = ERROR;
        
        // BỎ PrintWriter đi nhé!
        try {
            // 1. Lấy từ khóa tìm kiếm
            String search = request.getParameter("search");
            if (search == null) {
                search = "";
            }
            
            // 2. Gọi DAO
            ProductDAO dao = new ProductDAO();
            List<ProductDTO> list = dao.getProductWithName(search);

            // 3. Đẩy dữ liệu vào request
            request.setAttribute("LIST_PRODUCT", list);

            // 4. Thành công
            url = SUCCESS;
            
        } catch (Exception e) {
            log("Error at ListProductController: " + e.toString());
        } finally {
            // Lúc này forward mới chạy ngon lành
            request.getRequestDispatcher(url).forward(request, response);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods...">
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
    // </editor-fold>
}