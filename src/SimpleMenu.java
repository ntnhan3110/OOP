import java.util.Scanner;


public class SimpleMenu {
    public static void SpMenu() {
        Scanner scanner = new Scanner(System.in);
        DanhSachHoaDon hoaDon = new DanhSachHoaDon();
        DanhSachPhieuThue phieuThue = new DanhSachPhieuThue();
        
        while (true) {
            System.out.println("============Menu=================");
            System.out.println("1.Menu quản lý khách hàng");
            System.out.println("2.Menu quản lý phòng");
            System.out.println("3.Menu quản lý phiếu thuê");
            System.out.println("4.Menu quản lý dịch vụ");
            System.out.println("5.Menu quản lý hoá đơn");
            System.out.println("6.Menu quản lý nhân viên");
            System.out.println("7.Menu quản lý nhập hàng");
            System.out.println("0.EXIT");

            System.out.print("Nhập lựa chọn của bạn: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                DanhSachKhachHang.MenuKH();
                    break;
                case 2:
                DanhSachPhong.Menu();
                    break;
                case 3: 
                 DanhSachPhieuThue.Menu();
                 break;
                 case 4:
                 DanhSachDichVu.MenuDV();
                 break;
                 case 5:
                 DanhSachHoaDon.MenuHD();
                 break;
                 case 6:
                 DanhSachNhanVien.MenuNV();
                break;
                case 7:
                DanhSachPhieuNhapHang.MenuPN();
                break;
                case 0:
                    System.out.println("Kết thúc chương trình.");
                    scanner.close(); // Đóng Scanner trước khi thoát chương trình
                    System.exit(0); // Kết thúc chương trình
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        }
    }
}
