import java.time.LocalDate;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("********************PRODUCT MANAGEMENT****************");
            System.out.println("1. Danh sách sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Thống kê số lượng sản phẩm theo danh mục");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> ProductDAO.showAllProducts();

                case 2 -> {
                    System.out.print("Tên: ");
                    String name = sc.nextLine();
                    System.out.print("Giá: ");
                    float price = Float.parseFloat(sc.nextLine());
                    System.out.print("Tiêu đề: ");
                    String title = sc.nextLine();
                    System.out.print("Danh mục: ");
                    String catalog = sc.nextLine();

                    Product p = new Product(
                            name, price, title,
                            LocalDate.now(), catalog
                    );
                    ProductDAO.addProduct(p);
                }

                case 3 -> {
                    System.out.print("ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Tên mới: ");
                    String name = sc.nextLine();
                    System.out.print("Giá mới: ");
                    float price = Float.parseFloat(sc.nextLine());
                    System.out.print("Tiêu đề: ");
                    String title = sc.nextLine();
                    System.out.print("Danh mục: ");
                    String catalog = sc.nextLine();
                    ProductDAO.updateProduct(id, name, price, title, catalog, true);
                }

                case 4 -> {
                    System.out.print("ID cần xóa: ");
                    ProductDAO.deleteProduct(
                            Integer.parseInt(sc.nextLine()));
                }

                case 5 -> {
                    System.out.print("Nhập tên: ");
                    ProductDAO.searchProductByName(sc.nextLine());
                }

                case 6 -> ProductDAO.sortByPriceASC();

                case 7 -> ProductDAO.statisticByCatalog();

                case 0 -> {
                    System.out.println("Thoát chương trình");
                    return;
                }
            }
        }
    }
}
