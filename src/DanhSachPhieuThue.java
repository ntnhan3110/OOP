import java.io.*;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Date;
import java.util.Scanner;

interface PhieuThue {
        void NhapPhieu(); // định nghĩa một bộ các phương thức mà các lớp khác nhau có thể triển khai theo cách của riêng mình.
        void XuatPhieu();
        void tinhTongTienThue();
    }
public class DanhSachPhieuThue implements Serializable {
    // Danh sách mã nhân viên hợp lệ
    private static final int[] danhSachMaNV = {001, 002, 003,004}; // Thêm các mã nhân viên khác nếu cần
    private String maPhieuThue;
    private String MaKH;
    private int MaNV;
    private String MaPhong;
    private Date NgayThue;
    private Date NgayTra;
    private Double TongTienThue;
    private static Scanner sc = new Scanner(System.in); 

    // CONSTRUCTOR
    public DanhSachPhieuThue() {
        // Khởi tạo ngày mặc định hoặc thiết lập chúng dựa trên yêu cầu của bạn
        this.NgayThue = new Date();
        this.NgayTra = new Date();
    }
  
    public DanhSachPhieuThue(String maPhieuThue, String MaKH, int MaNV, String MaPhong, Date NgayThue, Date NgayTra, double TongTienThue) {
        this.maPhieuThue = maPhieuThue;
        this.MaKH = MaKH;
        this.MaNV = MaNV;
        this.MaPhong = MaPhong;
        this.NgayThue = NgayThue;
        this.NgayTra = NgayTra;
        this.TongTienThue = TongTienThue;
    }
    
    // SETTERS
    public void setmaPhieuThue(String maPhieuThue) {
        this.maPhieuThue= maPhieuThue;
    }

    public void setMaKH(String MaKH) {
        this.MaKH = MaKH;
    }

    public void setMaNV(int MaNV) {
        this.MaNV = MaNV;
    }

    public void setMaPhong(String MaPhong) {
        this.MaPhong = MaPhong;
    }

    public void setNgayThue(Date NgayThue) {
        this.NgayThue = NgayThue;
    }

    public void setNgayTra(Date NgayTra) {
        this.NgayTra = NgayTra;
    }

    public void setTongTienThue (double TongTienThue) {
        this.TongTienThue = TongTienThue;
    }

    // GETTERS
    public String getmaPhieuThue() {
        return maPhieuThue;
    }

    public String getMaKH() {
        return MaKH;
    }

    public int getMaNV() {
        return MaNV;
    }

    public String getMaPhong() {
        return MaPhong;
    }

    public Date getNgayThue() {
        return NgayThue;
    }

    public Date getNgayTra() {
        return NgayTra;
    }

    public Double getTongTienThue() {
        return TongTienThue;
    }   
    // Thêm phương thức kiểm tra mã nhân viên
    public boolean kiemTraMaNV(int maNV) {
        for (int MaNV : danhSachMaNV) {
            if (maNV == MaNV) {
                return true;
            }
        }
        return false;
    }
    // NHẬP PHIẾU THUÊ
    public void NhapPhieu() {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.print("Nhập mã nhân viên: ");
            int maNV;
            while (true) {
                try {
                    maNV = Integer.parseInt(sc.nextLine());
                    break; 
                } catch (NumberFormatException e) {
                    System.out.println("Vui lòng nhập một số nguyên. Nhập lại: ");
                }
            }
            if (kiemTraMaNV(maNV)) {
                setMaNV(maNV);
                System.out.println("Đăng nhập thành công!");
                break;  
            } else {
                System.out.println("Mã nhân viên không hợp lệ. Vui lòng nhập lại !!!");
            }
        } while (true);
        System.out.print("Nhập mã phiếu thuê: ");
        maPhieuThue = sc.nextLine();
        System.out.print("Nhập mã khách hàng: ");
        setMaKH(sc.nextLine());
     
         int maPhongInput;
        do {
            System.out.print("Nhập mã phòng: ");
            maPhongInput = sc.nextInt();
            sc.nextLine();  
            if ((maPhongInput >= 101 && maPhongInput <= 105) || (maPhongInput >= 201 && maPhongInput <= 205)) {
                setMaPhong(String.valueOf(maPhongInput));
            } else {
                System.out.println("Mã phòng không tồn tại. Xin mời nhập lại :> ");
                // You might want to handle this case based on your requirements
            }
        } while (!((maPhongInput >= 101 && maPhongInput <= 105) || (maPhongInput >= 201 && maPhongInput <= 205)));

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm", new Locale("vi", "VN"));
        dateFormat.setDateFormatSymbols(new DateFormatSymbols(new Locale("vi", "VN")));
        // kiem tra phan nhap ngay thang gio v.v
        boolean Ktra = false;
        do {
            try {
                System.out.print("Nhập ngày thuê (dd/MM/yyyy HH:mm): ");
                setNgayThue(dateFormat.parse(sc.nextLine()));
        
                System.out.print("Nhập ngày trả (dd/MM/yyyy HH:mm): ");
                setNgayTra(dateFormat.parse(sc.nextLine()));
                Ktra = true; 
            } catch (ParseException e) {
                System.out.println("Ngày không hợp lệ. Vui lòng nhập lại.");

            }
        } while (!Ktra);
             tinhTongTienThue();   // Tính tổng tiền dựa trên số giờ giữa thời điểm nhận phòng và thời điểm trả phòng
    }
    // XUẤT PHIẾU THUÊ
    public void XuatPhieu() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm", new Locale("vi", "VN"));
        dateFormat.setDateFormatSymbols(new DateFormatSymbols(new Locale("vi", "VN")));
      
        System.out.println("Mã phiếu thuê: " + getmaPhieuThue());
        System.out.println("Mã khách hàng: " + getMaKH());
        System.out.println("Mã nhân viên: " + getMaNV());
        System.out.println("Mã Phòng: " + getMaPhong());
        System.out.println("Tổng tiền thuê: " + getTongTienThue()); 
        System.out.println("Ngày thuê (ngày/tháng/năm & giờ): " + dateFormat.format(getNgayThue()));
        System.out.println("Ngày thuê (ngày/tháng/năm & giờ): " + dateFormat.format(getNgayTra()));
    }
     public void tinhTongTienThue() {
        long giay = Math.abs(NgayTra.getTime() - NgayThue.getTime());
        long gio = giay / (60 * 60 * 1000); // Chuyển đổi milliseconds thành giờ
        double theogio;
        System.out.println("Nhập giá theo giờ phòng (Vip/Thường): ");
        theogio=sc.nextDouble();// Thiết lập giá theo giờ mong muốn của bạn
        TongTienThue = gio * theogio;
    }

    public static void Menu() {
        Scanner sc = new Scanner(System.in);
        // Tạo một đối tượng PhieuThue
        DanhSachPhieuThue phieuThue = new DanhSachPhieuThue();

        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhập thông tin phiếu thuê");
            System.out.println("2. Xuất thông tin phiếu thuê vào file HoaDon.txt");
            System.out.println("3. Hiển thị danh sách phiếu thuê từ file DanhSachPhieuThue.txt");
            System.out.println("0. Thoát chương trình");
            System.out.print("Nhập lựa chọn của bạn: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    // Nhập thông tin phiếu thuê
                    phieuThue.NhapPhieu();
                    phieuThue.XuatPhieu();
                    break;
                case 2:
                    // Xuất thông tin phiếu thuê vào file HoaDon.txt
                    DanhSachPhieuThue.ghiVaoFile( phieuThue);
                    break;
                case 3:
                    DanhSachPhieuThue.writeToFilePhieuThue(phieuThue);
                    break;
                case 0:
                    System.out.println("Thoát chương trình. Hẹn gặp lại!");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        }
    }
    private static void writeToFilePhieuThue(DanhSachPhieuThue phieuThue) {
         // printWriter nhận dạng kiểu nguyên thuỷ như , int , double , string....
        try (PrintWriter writer = new PrintWriter(new FileWriter("PhieuThue.txt",true))) {
             writer.println("Mã phiếu thuê: "+ phieuThue.getmaPhieuThue());
            writer.println("Mã khách hàng: "+ phieuThue.getMaKH());
            writer.println("Mã nhân viên: " +phieuThue.getMaNV());
            writer.println(("Mã phòng: " + phieuThue.getMaPhong()));
            writer.println("Ngày thuê /Tháng/Năm & Giờ: " +phieuThue.getNgayThue());
            writer.println("Ngày trả/Tháng/Năm & Giờ: " +phieuThue.getNgayTra());

            writer.println("Tổng tiền: " + phieuThue.getTongTienThue());
            writer.println("===================================================");
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Thêm phương thức ghiVaoFile để ghi đối tượng PhieuThue vào tập tin
    public static void ghiVaoFile( DanhSachPhieuThue phieuThue) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("HoaDon.txt",true))) {
            // Ghi dữ liệu vào tập tin theo định dạng đọc được , buferedWriter chỉ nhận kiểu string 
            writer.write("Mã phiếu thuê: " + phieuThue.getmaPhieuThue());
            writer.newLine();
            writer.write("Mã khách hàng: " + phieuThue.getMaKH());
            writer.newLine();
            writer.write("Mã nhân viên: " + phieuThue.getMaNV());
            writer.newLine();
            writer.write("Mã phòng: " + phieuThue.getMaPhong());
            writer.newLine();
            writer.write("Ngày thuê: " + phieuThue.getNgayThue());
            writer.newLine();
            writer.write("Ngày trả: " + phieuThue.getNgayTra());
            writer.newLine();
            writer.write("Tổng tiền thuê: " + phieuThue.getTongTienThue());
            writer.newLine();
            writer.write("================================================");
            writer.flush();

            System.out.println("Ghi vào file thành công.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

