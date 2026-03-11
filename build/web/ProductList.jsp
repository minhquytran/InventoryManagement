<%-- 
    Document   : ProductList
    Created on : Jan 16, 2026, 3:26:19 PM
    Author     : quyt2
--%>

<%@page import="dto.UserDTO"%>
<%@page import="java.util.List"%>
<%@page import="dto.ProductDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
           UserDTO loginUser = (UserDTO) session.getAttribute("LOGIN_USER");
               // Nếu chưa đăng nhập (null) -> Đá về trang Login ngay
               if (loginUser == null) {
                   response.sendRedirect("login.jsp");
                   return;
            }
            String roleID = loginUser.getRoleID();
        %>
        Welcome:<%=loginUser.getFullName()%></br>
        <a href="MainController?action=Logout">Logout</a> </br> </br> </br>
        
        <%
            String searchValue = request.getParameter("search");
            if(searchValue== null) searchValue = "";
        
        %>
        <form action="MainController" style="margin-bottom: 20px;">
            Search Product: 
            <input type="text" name="search" value="<%= searchValue%>" />

            <input type="submit" name="action" value="Search"/>

            <a href="MainController?action=Search&search=" style="text-decoration: none;">
                <input type="button" value="Show All"/>
            </a>
        </form>
        
            <table border="1" style="width: 100%; border-collapse: collapse;">
                <thead>
                    <tr style="background-color: #ddd;">
                        <th>No</th>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Category</th>
                        <th>Price</th>
                        <th>Stock</th>

                        <%-- Nếu là Admin (AD) thì mới hiện cột Action --%>
                        <% if ("AD".equals(roleID)) { %>
                        <th>Action</th>
                            <% } %>
                    </tr>
                </thead>
                <tbody>
                    <%
                        // 1. Lấy danh sách từ Controller gửi sang
                        List<ProductDTO> list = (List<ProductDTO>) request.getAttribute("LIST_PRODUCT");

                        // 2. Kiểm tra list có hàng không, có thì mới chạy vòng lặp
                        if (list != null && list.size() > 0) {
                            
                            // 3. Chạy vòng lặp for như Java bình thường
                            for (int i = 0; i < list.size(); i++) {
                                ProductDTO p = list.get(i);
                    %>
                    <tr>
                        <td><%= i + 1%></td>
                        <td><%= p.getId()%></td>
                        <td><%= p.getName()%></td>
                        <td><%= p.getCategory()%></td>
                        <td><%= p.getPrice()%></td>
                        <td><%= p.getStockQuantity()%></td>

                        <%-- Cột nút bấm cho Admin --%>
                        <% if ("AD".equals(roleID)) {%>
                        <td>
                            <a href="MainController?action=Edit&id=<%= p.getId() %>">Update</a>
                            |
                            <a href="MainController?action=Delete&id=<%= p.getId()%>" onclick="return confirm('Xóa hả?')">
                                Delete
                            </a>
                        </td>
                        <% } %>
                    </tr>
                    <%
                            }
                        } 
%>
                </tbody>
            </table>
                <%if("AD".equals(roleID)){%>
                <br><a href="MainController?action=FormInsertProduct">
                    <button type="button">Add New Product</button>
                </a>
                <%}%>
    </body>
</html>
