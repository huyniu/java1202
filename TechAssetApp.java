package bai1202;

import java.util.ArrayList;
import java.util.Scanner;

public class TechAssetApp {
    private static ArrayList<Asset> assetList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Dữ liệu mẫu
        assetList.add(new Computer("MT01", "MacBook Pro M3", 45000000, 2, "M3 Pro", "16GB"));
        assetList.add(new NetworkDevice("NW01", "Cisco Switch", 12000000, 3, 24));

        int choice = 0;
        while (choice != 6) {
            System.out.println("\n=== HỆ THỐNG QUẢN LÝ TÀI SẢN TECHASSET ===");
            System.out.println("1. Nhập tài sản mới");
            System.out.println("2. Xuất báo cáo tài sản");
            System.out.println("3. Tìm kiếm theo Mã Tài Sản (Overloading 1)");
            System.out.println("4. Tìm kiếm theo Giá Tối Thiểu (Overloading 2)");
            System.out.println("5. Sửa giá mua tài sản");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng (1-6): ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1: addAsset(); break;
                case 2: reportAssets(); break;
                case 3:
                    System.out.print("Nhập mã tài sản cần tìm: ");
                    searchAsset(scanner.nextLine()); // Gọi hàm Overload 1
                    break;
                case 4:
                    System.out.print("Nhập mức giá tối thiểu: ");
                    searchAsset(Double.parseDouble(scanner.nextLine())); // Gọi hàm Overload 2
                    break;
                case 5: updatePrice(); break;
                case 6: System.out.println("Thoát chương trình."); break;
                default: System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }

    // --- Phương thức Đa hình (Polymorphism) ---
    // Phương thức này chấp nhận bất kỳ đối tượng nào kế thừa từ Asset
    public static void showValue(Asset a) {
        System.out.printf("Tài sản: %s | Giá trị hiện tại sau khấu hao: %,.0f VNĐ\n",
                a.getAssetCode(), a.getMarketValue());
    }

    // --- Các phương thức Nạp chồng (Overloading) ---
    // Nạp chồng 1: Tìm theo kiểu String (Mã tài sản)
    public static void searchAsset(String code) {
        System.out.println("\n--- Kết quả tìm kiếm theo mã: " + code + " ---");
        boolean found = false;
        for (Asset a : assetList) {
            if (a.getAssetCode().equalsIgnoreCase(code)) {
                a.displayInfo();
                showValue(a);
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy tài sản.");
    }

    // Nạp chồng 2: Tìm theo kiểu double (Giá gốc tối thiểu)
    public static void searchAsset(double minPrice) {
        System.out.println("\n--- Kết quả tìm kiếm tài sản có giá > " + minPrice + " ---");
        boolean found = false;
        for (Asset a : assetList) {
            if (a.purchasePrice > minPrice) {
                a.displayInfo();
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy tài sản phù hợp.");
    }

    // --- Chức năng thêm và sửa ---
    private static void addAsset() {
        System.out.println("1. Máy tính | 2. Thiết bị mạng");
        System.out.print("Chọn loại tài sản: ");
        String type = scanner.nextLine();

        System.out.print("Mã tài sản: "); String code = scanner.nextLine();
        System.out.print("Tên tài sản: "); String name = scanner.nextLine();
        System.out.print("Giá mua: "); double price = Double.parseDouble(scanner.nextLine());
        System.out.print("Số năm đã sử dụng: "); int years = Integer.parseInt(scanner.nextLine());

        if (type.equals("1")) {
            System.out.print("CPU: "); String cpu = scanner.nextLine();
            System.out.print("RAM: "); String ram = scanner.nextLine();
            assetList.add(new Computer(code, name, price, years, cpu, ram));
            System.out.println("Thêm Máy tính thành công!");
        } else if (type.equals("2")) {
            System.out.print("Số cổng (Ports): "); int ports = Integer.parseInt(scanner.nextLine());
            assetList.add(new NetworkDevice(code, name, price, years, ports));
            System.out.println("Thêm Thiết bị mạng thành công!");
        } else {
            System.out.println("Loại tài sản không hợp lệ.");
        }
    }

    private static void reportAssets() {
        System.out.println("\n--- BÁO CÁO TÀI SẢN ---");
        for (Asset a : assetList) {
            a.displayInfo();
            showValue(a); // Gọi hàm thể hiện tính đa hình
            System.out.println("-".repeat(50));
        }
    }

    private static void updatePrice() {
        System.out.print("Nhập mã tài sản cần sửa giá: ");
        String code = scanner.nextLine();
        for (Asset a : assetList) {
            if (a.getAssetCode().equalsIgnoreCase(code)) {
                System.out.print("Nhập giá mới: ");
                a.setPurchasePrice(Double.parseDouble(scanner.nextLine()));
                System.out.println("Cập nhật giá thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy mã tài sản này.");
    }
}