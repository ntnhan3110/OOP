import java.io.*;
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;


public class DanhSachHoaDon implements Serializable { //serializable là interface giúp lưu trữ đối tượng mà ko gặp các vấn đề liên quan tới việc lưu trữ
    private int MaPT;
    private String MaHD;
    private String MaKH;
    private int MaNV;
    private Date NgayLap;
    private Double TienSDDV;
    private Double TongTienThue;
    private Double ThanhTien;
    private static Scanner sc = new Scanner(System.in);
    private static final int MAX_HOA_DON = 100; // Số lượng tối đa hoá đơn
    private static DanhSachHoaDon[] danhSachHoaDons = new DanhSachHoaDon[MAX_HOA_DON];
    private static int soLuongHoaDon = 0;
    // CONSTRUCTOR
    public DanhSachHoaDon() {
    this.NgayLap = new Date();
    }

    public DanhSachHoaDon(int MaPT,String MaHD, String MaKH, int MaNV, Date NgayLap,Double TienSSDV, Double TongTienThue, Double ThanhTien) {
        this.MaPT=MaPT;
        this.MaHD = MaHD;
        this.MaKH = MaKH;
        this.MaNV = MaNV;
        this.NgayLap = NgayLap;
        this.TienSDDV = TienSSDV;
        this.TongTienThue = TongTienThue;
        this.ThanhTien = ThanhTien;

    }
    //SETTER
    public void setMaHD(String MaHD){
        this.MaHD = MaHD;
    }
    public void setMaKH(String MaKH) {
        this.MaKH = MaKH;
    }
    public void setMaNV (int MaNV) {
        this.MaNV = MaNV;
    }
    public void setNgayLap(Date NgayLap){
        this.NgayLap = NgayLap;
    }
    public void setTienSDDV (Double TienSDDV) {
        this.TienSDDV =TienSDDV;
    }
    public void setTongTienThue (Double TongTienThue) {
        this.TongTienThue = TongTienThue;
    }
    public void setThanhTien (Double ThanhTien) {
        this.ThanhTien = ThanhTien;
    }
    public void setMaPT(int MaPT) {
        this.MaPT = MaPT;
    }

   
    //GETTER 
    public String getMaHD() {
        return MaHD;
    }
    public int getMaNV() {
        return MaNV;
    }
    public String getMaKH() {
        return MaKH;
    }
    public Date getNgayLap() {
        return NgayLap;
    }
    public Double getTongTienThue() {
        return TongTienThue;
    }
    public Double getTienSDDV() {
        return TienSDDV;
    }
    public Double getThanhTien() {
        return ThanhTien;
    }
    public int getMaPT() {
        return MaPT;
    }

  
    public void NhapHoaDon() {
        System.out.println("==============Nhập Hoá Đơn==============");
        System.out.println("Nhập mã hoá đơn: ");
        MaHD = sc.nextLine();
        System.out.println("Nhập mã phiếu thuê:");
        MaPT = sc.nextInt();
        sc.nextLine();
        System.out.println("Khách hàng có sử dụng dịch vụ không ? ( Yes/No)");
        System.out.println("Nếu 'YES' bấm phím (1) || Nếu 'NO' bấm phím (2)");
     
    
        String input = sc.nextLine();
        if (input.equalsIgnoreCase("1")) {
            System.out.println("Nhập tiền sử dụng dịch vụ: ");
            TienSDDV = sc.nextDouble();
            System.out.println("Nhập tiền thuê: ");
            TongTienThue = sc.nextDouble();
    
            ThanhTien = TienSDDV + TongTienThue;
    
            System.out.println("Tiền SDDV: " + TienSDDV);
            System.out.println("Tiền Thuê: " + TongTienThue);
            System.out.println("Thành tiền: " + ThanhTien);
        } else if (input.equalsIgnoreCase("2")) {
            System.out.println("Nhập tiền thuê: ");
            TongTienThue = sc.nextDouble();
            System.out.println("Thành tiền: " +TongTienThue);
            }
    
        }
        public void XuatHoaDon() {
            System.out.println("=========Xuất hoá đơn==========");
            System.out.println("Mã hoá đơn: "+MaHD);
            System.out.println("Mã Phiếu Thuê: " +MaPT);
            System.out.println("Tiền SDDV: "+TienSDDV);
            System.out.println("Tiền thuê phòng: " +TongTienThue);
            System.out.println("Thành tiền: " +ThanhTien);
        }
    public static void MenuHD() {
        DanhSachHoaDon hoaDon = new DanhSachHoaDon();
        while (true) {
            System.out.println("============= MENU ================");
            System.out.println("1. Tính tổng tiền");
            System.out.println("2. Xuất bill vào file HoaDon.txt");
            System.out.println("3. Thông kê hoá đơn");
            System.out.println("0. Thoát chương trình");
            System.out.print("Nhập lựa chọn của bạn: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                     hoaDon.NhapHoaDon();
                     hoaDon.XuatHoaDon();
                    break;
                case 2:
                     writeToFile(hoaDon);
                     System.out.println("Xuất bill vào file HoaDon thành công. Xin mời bạn hãy kiểm tra");
                    break;
                case 3:
                    hoaDon.thongKeHoaDon();
                    System.out.println("Thống kê danh sách hoá đơn ");
                    break;
                case 0:
                    System.out.println("Thoát chương trình. Hẹn gặp lại!");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        }
    }
    private static void writeToFile(DanhSachHoaDon hoaDon) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("HoaDon.txt",true))) {
            writer.println("==================HOÁ ĐƠN========================");
            writer.println("Mã hoá đơn: " + hoaDon.getMaHD());
            writer.println("Mã phiếu thuê: "+ hoaDon.getMaPT());
            writer.println("Ngày lập: " + hoaDon.getNgayLap());
            writer.println("Tiền SDDV: " + hoaDon.getTienSDDV());
            writer.println("Tổng tiền thuê: " + hoaDon.getTongTienThue());
            writer.println("------------------------------------------");
            writer.println("Tổng cộng: " + hoaDon.getThanhTien());
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // private static void timHoaDonTongTienLonHon() {
    //     // Nhập số từ bàn phím
    //     System.out.print("Nhập tổng tiền cần so sánh: ");
    //     double soTienNhap = sc.nextDouble();
    //     sc.nextLine(); 
    //     boolean TimThay = false;
    
    //     // Thực hiện tìm kiếm trong danh sách hoá đơn
    //     for (int i = 0; i < soLuongHoaDon; i++) {
    //         // In ra thông tin hoá đơn để kiểm tra
    //         System.out.println("ThanhTien của hoá đơn " + i + ": " + danhSachHoaDons[i].getThanhTien());
    
    //         if (danhSachHoaDons[i].getThanhTien() != null && danhSachHoaDons[i].getThanhTien() > soTienNhap) {
    //             // Xuất thông tin hoá đơn có tổng tiền lớn hơn số nhập vào
    //             danhSachHoaDons[i].XuatHoaDon();
    //             TimThay = true;
    //         }
    //     }
    
    //     if (!TimThay) {
    //         System.out.println("Không có hoá đơn nào có tổng tiền lớn hơn " + soTienNhap);
    //     }
    // }
    // private static void timHoaDonTongTienNhoHon() {
    //     // Nhập số từ bàn phím
    //      System.out.print("Nhập tổng tiền cần so sánh: ");
    //     double soTienNhap = sc.nextDouble();
    //     sc.nextLine(); // Consume newline
    
    //     boolean TimThay = false;
    
    //     // Thực hiện tìm kiếm trong danh sách hoá đơn
    //     for (int i = 0; i < soLuongHoaDon; i++) {
    //         // In ra thông tin hoá đơn để kiểm tra
    //         System.out.println("ThanhTien của hoá đơn " + i + ": " + danhSachHoaDons[i].getThanhTien());
    
    //         if (danhSachHoaDons[i].getThanhTien() != null && danhSachHoaDons[i].getThanhTien() < soTienNhap) {
    //             // Xuất thông tin hoá đơn có tổng tiền lớn hơn số nhập vào
    //             danhSachHoaDons[i].XuatHoaDon();
    //             TimThay = true;
    //         }
    //     }
    

    //     if (!TimThay) {
    //         System.out.println("Không có hoá đơn nào có tổng tiền nhỏ hơn " + soTienNhap);
    //     }
    // }

    private static void thongKeHoaDon() {
        // Thực hiện đọc từ file và thống kê
        double tongDoanhThu = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader("HoaDon.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                // Xử lý từng dòng trong file HoaDon.txt
                if (line.startsWith("Thành tiền:")) {
                    // Lấy giá trị từ dòng Thành tiền
                    double thanhTien = Double.parseDouble(line.substring(12).trim());
                    tongDoanhThu += thanhTien;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        // Xuất thông tin thống kê lên terminal
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        System.out.println("==================THỐNG KÊ========================");
        System.out.println("Ngày thống kê: " + sdf.format(new Date()));
        System.out.println("Tổng doanh thu từ file HoaDon.txt: " + tongDoanhThu);
        System.out.println("==================================================");
    }
   

}