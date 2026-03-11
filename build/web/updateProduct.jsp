<%@page import="dto.ProductDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Update Product</title>
    </head>
    <body>
        <h1>Update Product</h1>

        <%
            // Hứng dữ liệu "Pre-filled" từ Controller
            ProductDTO p = (ProductDTO) request.getAttribute("PRODUCT_DETAIL");
            if (p == null) return; 
        %>

        <form action="MainController" method="POST">
            
            ID: <input type="text" name="id" value="<%= p.getId() %>" readonly/><br/>

            Name: <input type="text" name="name" value="<%= p.getName() %>" required/><br/>
            
            Category: <input type="text" name="category" value="<%= p.getCategory() %>" required/><br/>
            
            Price: <input type="number" step="0.01" name="price" value="<%= p.getPrice() %>" required/><br/>
            
            Stock: <input type="number" name="stockQuantity" value="<%= p.getStockQuantity() %>" required/><br/>

            <input type="submit" name="action" value="UpdateProduct"/>
            
        </form>
    </body>
</html>