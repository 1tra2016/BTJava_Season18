import java.math.BigDecimal;
import java.sql.*;
public class ProductDAO{
    public static void showAllProducts() {
        String sql = "CALL read(?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            CallableStatement cs = con.prepareCall(sql);
            cs.registerOutParameter(1, Types.REF_CURSOR);
            cs.execute();

            ResultSet rs = (ResultSet) cs.getObject(1);

            System.out.println("ID | Name | Price | Catalog");
            while (rs.next()) {
                System.out.printf("%d | %s | %.2f | %s%n",
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getFloat("product_price"),
                        rs.getString("product_catalog"));
            }
            con.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void addProduct(Product p) {
        String sql = "CALL add_product(?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            CallableStatement cs = con.prepareCall(sql);
            cs.setString(1, p.getName());
            cs.setBigDecimal(2, BigDecimal.valueOf(p.getPrice()));
            cs.setString(3, p.getTitle());
            cs.setString(4, p.getCatalog());
            cs.setBoolean(5, p.getStatus());
            cs.execute();

            con.commit();
            System.out.println("✔ Thêm sản phẩm thành công");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void updateProduct(int id, String name, float price,
                                     String title, String catalog, boolean status) {
        String sql = "CALL update_product(?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection()) {
            CallableStatement cs = con.prepareCall(sql);
            cs.setInt(1, id);
            cs.setString(2, name);
            cs.setBigDecimal(3, BigDecimal.valueOf(price));
            cs.setString(4, title);
            cs.setString(5, catalog);
            cs.setBoolean(6, status);
            cs.execute();

            System.out.println("✔ Cập nhật thành công");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static void deleteProduct(int id) {
        String sql = "CALL delete_product(?)";
        try (Connection con = DBConnection.getConnection()) {
            CallableStatement cs = con.prepareCall(sql);
            cs.setInt(1, id);
            cs.execute();
            System.out.println("✔ Xóa thành công");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static void searchProductByName(String name) {
        String sql = "CALL find_product_by_name(?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            CallableStatement cs = con.prepareCall(sql);
            cs.setString(1, name);
            cs.registerOutParameter(2, Types.REF_CURSOR);
            cs.execute();

            ResultSet rs = (ResultSet) cs.getObject(2);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("product_id") + " | " +
                                rs.getString("product_name") + " | " +
                                rs.getFloat("product_price")
                );
            }
            con.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void sortByPriceASC() {
        String sql = "SELECT * FROM Product ORDER BY Product_Price ASC";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("product_id") + " | " +
                                rs.getString("product_name") + " | " +
                                rs.getFloat("product_price"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void statisticByCatalog() {
        String sql = "CALL statis_by_catelog(?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            CallableStatement cs = con.prepareCall(sql);
            cs.registerOutParameter(1, Types.REF_CURSOR);
            cs.execute();

            ResultSet rs = (ResultSet) cs.getObject(1);

            System.out.println("Danh mục | Số lượng");
            while (rs.next()) {
                System.out.println(
                        rs.getString("product_catalog") + " | " +
                                rs.getInt("total_product")
                );
            }
            con.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void searchProductByID(int id) {
        String sql =  "CALL get_infor_product(?,?)";
        try(Connection con = DBConnection.getConnection()){
            con.setAutoCommit(false);
            CallableStatement cs = con.prepareCall(sql);
            cs.setInt(1, id);
            cs.registerOutParameter(2, Types.REF_CURSOR);
            cs.execute();

            ResultSet rs = (ResultSet) cs.getObject(2);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("product_id") + " | " +
                                rs.getString("product_name") + " | " +
                                rs.getFloat("product_price") + " | "+
                                rs.getString("product_catalog")
                );
            }
            con.commit();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}