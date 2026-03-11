<%-- 
    Document   : FormInsertProduct
    Created on : Jan 20, 2026, 1:05:10 PM
    Author     : quyt2
--%>

<%@page import="dto.ProductDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Form Insert Product Page</title>
    </head>
    <body>
        
        
        <%
            ProductDTO p = new ProductDTO();
        %>

        <form action="MainController" method="POST">
            
            ID: <input type="text" name="id" value="<%= p.getId() %>" required=""/><br/>

            Name: <input type="text" name="name" value="<%= p.getName() %>" required/><br/>
            
            Category: <input type="text" name="category" value="<%= p.getCategory() %>" required/><br/>
            
            Price: <input type="number" step="0.01" name="price" value="<%= p.getPrice() %>" required/><br/>
            
            Stock: <input type="number" name="stockQuantity" value="<%= p.getStockQuantity() %>" required/><br/>

            <button type="submit" name="action" value="Maincontroller?action=Insert?insert=p">Submit</button>
            <button type="submit" name="action" value="Maincontroller?action=Search?search=">Cancel</button>
        </form>
    </body>
</html>
