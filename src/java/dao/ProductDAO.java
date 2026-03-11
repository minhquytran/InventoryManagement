/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import dto.ProductDTO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import utils.DBUtils;
/**
 *
 * @author quyt2
 */
public class ProductDAO {
    private static final String UPDATE = "UPDATE tblProducts SET name=?, category=?, price=?, stockQuantity=? WHERE id=?";
    private static final String SEARCH = "SELECT id, name, category, price, stockQuantity FROM tblProducts WHERE name LIKE ?";
    private static final String INSERT = "INSERT INTO tblProducts(id, name, category, price, stockQuantity) VALUES(?,?,?,?,?)";
    private static final String SEARCH_BY_ID = "SELECT id, name, category, price, stockQuantity FROM tblProducts WHERE id = ?";
    private static final String DELETE = "DELETE FROM tblProducts WHERE id=?";
    
    
    public boolean insert(ProductDTO p) throws SQLException{
        boolean checkInsert = false;
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = utils.DBUtils.getConnection();
            if(conn!= null){
                ptm = conn.prepareStatement(INSERT);
                ptm.setString(1, p.getId());
                ptm.setString(2, p.getName());
                ptm.setString(3, p.getCategory());
                ptm.setDouble(4, p.getPrice());
                ptm.setInt(5, p.getStockQuantity());
                checkInsert= ptm.executeUpdate() > 0;
                
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            if(ptm!= null) ptm.close();
            if(conn!= null) conn.close();
        }
        return checkInsert;
    }
    
    public List<ProductDTO> getListProduct() throws SQLException {
        List <ProductDTO> listP = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        try {
            conn = utils.DBUtils.getConnection();
            if(conn!= null){
                String sql = "SELECT * FROM tblProducts";
                ptm= conn.prepareStatement(sql);
                rs= ptm.executeQuery();
                while(rs.next()){
                    String id = rs.getString("id");
                    String name = rs.getString("name");
                    String category = rs.getString("category");
                    double price = rs.getDouble("price");
                    int stockQuantity = rs.getInt("stockQuantity");
                    listP.add(new ProductDTO(id, name, category, price, stockQuantity));
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
        } finally {
            if(rs!=null){
                rs.close();
            }
            if (conn!= null) conn.close();
            if(ptm!= null) ptm.close();
            
        }
        return listP;
    }
    
    public List<ProductDTO> getProductWithName(String search) throws SQLException{
        List<ProductDTO> listP = new ArrayList<>();
        Connection conn = null;
        ResultSet rs = null;
        PreparedStatement ptm = null;
        try {
            conn = utils.DBUtils.getConnection();
            if(conn!= null){
                ptm=conn.prepareStatement(SEARCH);
                ptm.setString(1, "%"+search+"%");
                rs = ptm.executeQuery();
                while(rs.next()){
                    String id = rs.getString("id");
                    String name = rs.getString("name");
                    String category = rs.getString("category");
                    double price = rs.getDouble("price");
                    int stockQuantity = rs.getInt("stockQuantity");
                    listP.add(new ProductDTO(id, name, category, price, stockQuantity));
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
        } finally {
            if(conn!= null) conn.close();
            if(ptm!= null) ptm.close();
            if(rs!= null) rs.close();
            
        }
        return listP;
    }
    public ProductDTO getProductByID(String id) throws SQLException{
        ProductDTO product = new ProductDTO();
        Connection conn = null;
        PreparedStatement ptm = null;
        ResultSet rs = null;
        
        try {
            conn = utils.DBUtils.getConnection();
            if(conn!= null){
               ptm=conn.prepareStatement(SEARCH_BY_ID);
               ptm.setString(1, id);
               rs = ptm.executeQuery();
               if(rs.next()){
                   product.setId(rs.getString("id"));
                   product.setName(rs.getString("name"));
                   product.setCategory(rs.getString("category"));
                   product.setPrice(rs.getDouble("price"));
                   product.setStockQuantity(rs.getInt("stockQuantity"));
               }
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            if(conn!= null) conn.close();
            if(rs!= null) rs.close();
            if(ptm!= null) ptm.close();
        }
        return product;
    
    }
    
    
    public boolean update(ProductDTO product) throws SQLException{
        boolean checkUpdate = false;
        Connection conn= null;
        ResultSet rs = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            if (conn != null) {
                ptm = conn.prepareStatement(UPDATE);

                // Lưu ý: Index bắt đầu từ 1
                ptm.setString(1, product.getName());
                ptm.setString(2, product.getCategory());
                ptm.setDouble(3, product.getPrice());
                ptm.setInt(4, product.getStockQuantity());
                ptm.setString(5, product.getId()); // WHERE id = ?

                checkUpdate = ptm.executeUpdate() > 0;
            }
        } catch (ClassNotFoundException | SQLException e) {
        } finally {
            if (ptm != null) {
                ptm.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        
        return checkUpdate;
    }
    
    public boolean delete(String id) throws SQLException{
        boolean checkDelete = false;
        Connection conn = null;
        PreparedStatement ptm = null;
        try {
            conn = DBUtils.getConnection();
            if(conn!=null){
                ptm= conn.prepareStatement(DELETE);
                ptm.setString(1, id);
                checkDelete= ptm.executeUpdate()>0;
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            if(conn!=null) conn.close();
            if(ptm!= null) ptm.close();
            
        }
        
        
        return checkDelete;
    }
    
    
    
}
