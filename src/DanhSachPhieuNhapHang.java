import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class DanhSachPhieuNhapHang  {
    
    private String maPN;
    private String maNCC;
    private String maHang;
    private String tenHang;
    private String ngayNhap;
    private double soLuong;
    private double donGia;
    private double thanhTien;

    private static Scanner sc = new Scanner(System.in);
    // Constructor
    
        private static final int MAX_PHIEU_NHAP = 100;
        private  DanhSachPhieuNhapHang[] danhSachPhieuNhapHang;
        private int sl;
       
        public DanhSachPhieuNhapHang() {
            this.danhSachPhieuNhapHang = new DanhSachPhieuNhapHang[MAX_PHIEU_NHAP];
            this.sl = 0; 
        }
        
    
    public DanhSachPhieuNhapHang(String maPN, String maNCC, String maHang,String tenHang , String ngayNhap, double soLuong, double donGia,double thanhTien) {
        this.maPN = maPN;
        this.maNCC =maNCC;
        this.maHang = maHang;
        this.tenHang= tenHang;
        this.ngayNhap =ngayNhap;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.thanhTien = thanhTien;
    }
    
    
    public void NhapThongTinPhieuNhapHang() {
        System.out.println("===========Nhập Thông Tin Phiếu Nhập Hàng=================");
        System.out.println("Nhap ma phieu nhap: ");
        maPN = sc.nextLine();
        System.out.println ("Nhap ma nha cung cap:");
        maNCC = sc.nextLine();
        System.out.println("Nhap ma hang: ");
        maHang = sc.nextLine();
        System.out.println("Nhap ten hang: ");
        tenHang = sc.nextLine();
        System.out.println("Nhap ngay nhap(dd/mm/yyyy): ");
        ngayNhap = sc.nextLine();
        System.out.println("Nhap so luong: ");
        soLuong = sc.nextDouble();
        System.out.println("Nhap don gia: ");
        donGia = sc.nextDouble();
        thanhTien = soLuong * donGia;
       
    }
    public void XuatThongTinPhieuNhapHang() {
        System.out.println("\n\t\t\t\t\t==================XUẤT THÔNG TIN PHIẾU NHẬP HÀNG========================");
        System.out.println("==========================================================================================================================================================");
        System.out.printf("| %-8s | %-18s | %-10s | %-15s | %-15s | %-15s | %-8s | %-8s |\n", "MÃ PN", "MÃ NCC", "MÃ HÀNG", "TÊN HÀNG","NGÀY NHẬP", "SỐ LƯỢNG", "ĐƠN GIÁ","THÀNH TIỀN");
        System.out.printf("| %-8s | %-18s | %-10s | %-15s | %-15s | %-15s | %-8s | %-8s |\n", maPN, maNCC ,maHang, tenHang , ngayNhap, soLuong,donGia,thanhTien );
        System.out.println("==========================================================================================================================================================");
    }
    
    // SETTER
    public void setMaPN(String maPN) {
        this.maPN = maPN;
    }
    public void setMaNCC(String maNCC) {
        this.maNCC = maNCC;
    }
    public void setMaHang (String maHang) {
        this.maHang = maHang;
    }
    public void setTenHang (String tenHang) {
        this.tenHang = tenHang;
    }
    public void setNgayNhap (String ngayNhap) {
        this.ngayNhap = ngayNhap;
    }
    public void setSoLuong (double soLuong) {
        this.soLuong = soLuong;
    }
    public void setDonGia (double donGia) {
        this.donGia = donGia;
    }
    public void setThanhTien(int thanhTien){
        this.thanhTien = thanhTien;
    }
    //GETTER
    public String getMaPN () {
        return maPN;
    }
    public String getMaNCC () {
        return maNCC;
    }
    public String getMaHang () {
        return maHang;
    }
    public String getTenHang() {
        return tenHang;
    }
    public String getNgayNhap() {
        return ngayNhap;
    }
    public double getSoLuong() {
        return soLuong;
    }
    public double getDonGia() {
        return donGia;
    }
    public double getThanhTien() {
        return donGia*soLuong;
    }
   
   
        
        public void themPhieuNhapHang( DanhSachPhieuNhapHang phieuNhapHang) {
           
              if (sl < MAX_PHIEU_NHAP) {
                danhSachPhieuNhapHang[sl] = phieuNhapHang;
                sl++; 
                ghiVaoFile("phieunhaphang.txt"); // Thêm dòng này để cập nhật thông tin vào file ngay sau khi thêm nhan vien

            } else {
                System.out.println("Danh sách khách hàng đã đầy. Không thể thêm mới.");
   
        }
          
    }
       
        public void xoaPhieuNhapHang(String maPN) {
           
            int viTri = timViTriHang(maPN);
            if (viTri != -1) {
                for (int i = viTri; i < sl - 1; i++) {
                    danhSachPhieuNhapHang[i] = danhSachPhieuNhapHang[i + 1];
                }
                danhSachPhieuNhapHang[sl - 1] = null;
                    sl--;
                System.out.println("Xoá thông tin khách hàng thành công.");
                // Ghi lại vào file sau khi xoá
                ghiVaoFile("phieunhaphang.txt");
            } else {
                System.out.println("Không tìm thấy khách hàng có mã " + maPN);
            }
        }
      
        public void suaThongTinPhieuNhapHang(String maPN) {
            int viTri = timViTriHang(maPN);
            if (viTri != -1) {
                 DanhSachPhieuNhapHang PhieuNhapHangCanSua = danhSachPhieuNhapHang[viTri];
                // Thực hiện các thay đổi
                System.out.print("Nhập mã PN mới: ");
                PhieuNhapHangCanSua.setMaPN(sc.nextLine());
                System.out.print("Nhập mã NCC mới: ");
                PhieuNhapHangCanSua.setMaNCC(sc.nextLine());
                System.out.print("Nhập mã Hàng mới: ");
                PhieuNhapHangCanSua.setMaHang(sc.nextLine());
                System.out.print("Nhập tên hàng moi: ");
                PhieuNhapHangCanSua.setTenHang(sc.nextLine());
                System.out.print("Nhập ngày nhập mới: ");
                PhieuNhapHangCanSua.setNgayNhap(sc.nextLine());
                System.out.print("Nhập số lượng mới: ");
                PhieuNhapHangCanSua.setSoLuong(sc.nextDouble());
                System.out.println("Nhập đơn giá: ");
                PhieuNhapHangCanSua.setDonGia(sc.nextDouble());
                  System.out.println("\n\t\t\t\t\t=======THÔNG TIN PHIEU NHAP HANG=======");
                System.out.println("====================================================================================================================================================================================================================================");
                System.out.printf("| %-8s | %-18s | %-10s | %-15s | %-15s | %-15s | %-8s | %-8s |\n", "MÃ PN", "MÃ NCC", "MÃ HÀNG", "TÊN HÀNG","NGÀY NHẬP", "SỐ LƯỢNG", "ĐƠN GIÁ","THÀNH TIỀN");
                System.out.printf("| %-8s | %-18s | %-10s | %-15s | %-15s | %-15s | %-8s | %-8s |\n",
                        PhieuNhapHangCanSua.getMaPN(),
                        PhieuNhapHangCanSua.getMaNCC(),
                        PhieuNhapHangCanSua.getMaHang(), // Sửa ở đây để thêm tên vào cột TÊN
                        PhieuNhapHangCanSua.getTenHang(),
                        PhieuNhapHangCanSua.getNgayNhap(),
                        PhieuNhapHangCanSua.getSoLuong(),
                        PhieuNhapHangCanSua.getDonGia(),
                        PhieuNhapHangCanSua.getThanhTien());
                        
                System.out.println("=========================================================================================================================================================================================================================================");
                
                System.out.println("Sửa thông tin nhân viên thành công.");
        
                // Cập nhật thông tin trong file
                ghiVaoFile("phieunhaphang.txt");
            } else {
                System.out.println("Không tìm thấy nhân viên có mã " + maPN);
            }
        } 
         public void timKiemTheoMaNhanVien(String maPN) {
            boolean found = false;
            for (int i = 0; i < sl; i++) {
                DanhSachPhieuNhapHang dsHang = danhSachPhieuNhapHang[i];
                if (dsHang != null && dsHang.getMaPN().equalsIgnoreCase(maPN)) {
                    hienThiThongTinPhieuNhapHang(dsHang);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("Không tìm thấy khách hàng có mã " +maPN);
            }
        }
        
        public void timKiemTheoMaNCC(String maNCC) {
            boolean found = false;
            for (int i = 0; i < sl; i++) {
                DanhSachPhieuNhapHang dsHang = danhSachPhieuNhapHang[i];
            if (dsHang != null && dsHang.getMaNCC().equalsIgnoreCase(maNCC)) {
                    hienThiThongTinPhieuNhapHang(dsHang);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("Không tìm thấy nhân viên có họ " + maNCC);
            }
        }
            
        public void timKiemTheoTenHang(String tenHang) {
            boolean found = false;
            tenHang = tenHang.trim(); // Chuẩn hóa chuỗi nhập vào
            for (int i =0; i< sl; i++) {
                DanhSachPhieuNhapHang dsHang = danhSachPhieuNhapHang[i];
                if(dsHang != null && dsHang.getTenHang().equalsIgnoreCase(tenHang)) {
                    hienThiThongTinPhieuNhapHang(dsHang);
                    found =true;
                }
            }
            if (!found) {
                System.out.println("Không tìm thấy nhân viên có tên " +tenHang);
            }
        }
        
   
        public void timKiemPhieuNhapHang(String maNV) {
            // Call the specific search methods based on user input
            System.out.println("1. Ấn phím 1 để tìm kiếm theo Mã");
            System.out.println("2. Ấn phím 2 để tìm kiếm theo Họ");
            System.out.println("3. Ấn phím 3 để tìm kiếm theo Tên");
            System.out.print(" Lựa chọn của bạn là: ");
            int select = sc.nextInt();
            sc.nextLine(); // Consume newline character
    
            switch (select) {
                case 1:
                    System.out.println("Nhập Mã cần tìm kiếm: ");
                    String maTimKiem =sc.nextLine();  
                    timKiemTheoMaNhanVien(maTimKiem);
                    break;
                case 2:
                    System.out.print("Nhập NCC cần tìm kiếm: ");
                    String NCCTimKiem = sc.nextLine();
                    timKiemTheoMaNCC(NCCTimKiem);
                    break;
                case 3:
                    System.out.print("Nhập Tên cần tìm kiếm: ");
                    String tenTimKiem = sc.nextLine();
                    timKiemTheoTenHang(tenTimKiem);
                    break;
                default:
                    System.out.println("Loại tìm kiếm không hợp lệ.");
            }
        }
        public void thongKeTheoTenHang(String tenHang) {
    int soLuongNhap = 0;
    double tongThanhTien = 0;

    for (int i = 0; i < sl; i++) {
        DanhSachPhieuNhapHang dsHang = danhSachPhieuNhapHang[i];
        if (dsHang != null && dsHang.getTenHang().equalsIgnoreCase(tenHang)) {
            soLuongNhap += dsHang.getSoLuong();
            tongThanhTien += dsHang.getThanhTien();
        }
    }

    System.out.println("Thống kê theo tên hàng: " + tenHang);
    System.out.println("Số lượng nhập: " + soLuongNhap);
    System.out.println("Tổng thành tiền: " + tongThanhTien);
}
        public void thongKeTheoNhaCungCap(String maNCC) {
    int soLuongNhap = 0;

    for (int i = 0; i < sl; i++) {
        DanhSachPhieuNhapHang dsHang = danhSachPhieuNhapHang[i];
        if (dsHang != null && dsHang.getMaNCC().equalsIgnoreCase(maNCC)) {
            soLuongNhap += dsHang.getSoLuong();
        }
    }

    System.out.println("Thống kê theo nhà cung cấp (" + maNCC + "): ");
    System.out.println("Số lượng nhập: " + soLuongNhap);
}
        // Chỉ hiển thị phần tìm theo họ, tên, mã của khách hàng
        private void hienThiThongTinPhieuNhapHang(DanhSachPhieuNhapHang dsHang) {
            System.out.println("\n\t\t\t\t\t=======THÔNG TIN PHIEU NHAP HANG=======");
            System.out.println("==========================================================================================================================================================");
            System.out.printf("| %-8s | %-18s | %-10s | %-15s | %-15s | %-15s | %-8s | %-8s |\n", "MÃ PN", "MÃ NCC", "MÃ HÀNG", "TÊN HÀNG","NGÀY NHẬP", "SỐ LƯỢNG", "ĐƠN GIÁ","THÀNH TIỀN");
System.out.println("==========================================================================================================================================================");
        
            if (dsHang != null) {
                System.out.printf("| %-8s | %-18s | %-10s | %-15s | %-15s | %-15s | %-8s | %-8s |\n",
                        dsHang.getMaPN(),
                        dsHang.getMaNCC(),
                        dsHang.getMaHang(),
                        dsHang.getTenHang(),
                        dsHang.getNgayNhap(),
                        dsHang.getSoLuong(),
                        dsHang.getDonGia(),
                        dsHang.getThanhTien());
                System.out.println("==========================================================================================================================================================");
            }
        }
       
            private int timViTriHang(String maPN) {
            
            for (int i = 0; i < sl; i++) {
                if (danhSachPhieuNhapHang[i].getMaPN().equals(maPN)) {
                    return i;
                }
            }
            return -1; // Trả về -1 nếu không tìm thấy
        }
      
         public DanhSachPhieuNhapHang[] getDanhSachPhieuNhapHang() {
            return danhSachPhieuNhapHang;
        }
 
         public DanhSachPhieuNhapHang[] hienThiTongTienPhieuNhap() {
        double tongTien = 0;

        for (int i = 0; i < sl; i++) {
            if (danhSachPhieuNhapHang[i] != null) {
                tongTien += danhSachPhieuNhapHang[i].getThanhTien();
            }
        }

        System.out.println("Tổng tiền của các phiếu nhập hàng: " + tongTien);
            return null;
    }
        //Xuất toàn bộ thông tin của khách hàng
      
        public void hienThiThongTinPhieuNhapHang() {
            System.out.println("\n\t\t\t==================DANH SÁCH PHIEU NHAP HANG======================");

            System.out.println("==========================================================================================================================================================");
            System.out.printf("| %-8s | %-18s | %-10s | %-15s | %-15s | %-15s | %-8s | %-8s |\n", "MÃ PN", "MÃ NCC", "MÃ HÀNG", "TÊN HÀNG","NGÀY NHẬP", "SỐ LƯỢNG", "ĐƠN GIÁ","THÀNH TIỀN");
            for (DanhSachPhieuNhapHang dsHang : danhSachPhieuNhapHang) {
                if (dsHang != null) {
                    System.out.println("==========================================================================================================================================================");
                    System.out.printf("| %-8s | %-18s | %-10s | %-15s | %-15s | %-15s | %-8s | %-8s |\n",
                            dsHang.getMaPN(),
                            dsHang.getMaNCC(),
                            dsHang.getMaHang(),
                            dsHang.getTenHang(),
                            dsHang.getNgayNhap(),
                            dsHang.getSoLuong(),
                            dsHang.getDonGia(),
                            dsHang.getThanhTien());
                    System.out.println("==========================================================================================================================================================");
                }
            }
        }
         

        
        public void docTuFile(String tenFile) {
            try (Scanner fileScanner = new Scanner(new File(tenFile))) {
                danhSachPhieuNhapHang = new DanhSachPhieuNhapHang[MAX_PHIEU_NHAP];
                sl = 0;
        
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    String[] tokens = line.split(",");
        
                    // Ensure that the array has enough elements before accessing them
                    if (tokens.length >= 8) {
                        DanhSachPhieuNhapHang dsHang = new DanhSachPhieuNhapHang(
                                tokens[0],
                                tokens[1],
                                tokens[2],
                                tokens[3],
                                tokens[4],
                                Double.parseDouble(tokens[5]),
                                Double.parseDouble(tokens[6]),
                                Double.parseDouble(tokens[7])                                      
                        );
                        themPhieuNhapHang(dsHang);
                    } else {
                        // Handle the case where the line does not contain enough tokens
                        System.out.println(line);
                    }
                }
            } catch (FileNotFoundException e) {
                System.err.println("Không tìm thấy file: " + tenFile);
            }
        }
        
          public void ghiVaoFile(String tenFile) {
            try (PrintWriter writer = new PrintWriter(new FileWriter(tenFile))) {
                for (int i = 0; i < sl; i++) {
                    DanhSachPhieuNhapHang dsHang = danhSachPhieuNhapHang[i];
                    writer.println(dsHang.getMaPN() + "," +
                            dsHang.getMaNCC() + "," +
                            dsHang.getMaHang() + "," +
                            dsHang.getTenHang() + "," +
                            dsHang.getNgayNhap() + "," +
                            dsHang.getSoLuong() +"," +
                            dsHang.getDonGia() +","+
                            dsHang.getThanhTien());

                }
            } catch (IOException e) {
                System.err.println("Lỗi khi ghi vào file: " + tenFile);
            }
        }   
     
     public static void MenuPN() {
       
        DanhSachPhieuNhapHang dsHang = new DanhSachPhieuNhapHang();
        dsHang.docTuFile("phieunhaphang.txt");
         // Hiển thị menu
    while (true) {
        System.out.println("============================MENU PHIẾU NHẬP=============================");
        System.out.println("|\t1. Nhấn phím 1 để thêm phiếu nhập                              |");
        System.out.println("|\t2. Nhấn phím 2 để xoá thông tin phiếu nhập                     |");
        System.out.println("|\t3. Nhấn phím 3 để sửa thông tin phiếu nhập                     |");
        System.out.println("|\t4. Nhấn phím 4 để tìm kiếm thông tin phiếu nhập                |");
        System.out.println("|\t5. Nhấn phím 5 để hiển thị danh sách phiếu nhập                |");
        System.out.println("|\t6. Nhấn phím 6 để hiển thị tổng tiền của phiếu nhập            |");
        System.out.println("|\t7. Nhấn phím 7 để thống kê hàng theo tên                       |");
        System.out.println("|\t8. Nhấn phím 8 để thống kê hàng theo nhà cung cấp              |");
        System.out.println("|\t0. Thoát                                                       |");
        System.out.println("=======================================================================");
        System.out.print("Mời bạn (nhập) lựa chọn: "); 
          int choice = sc.nextInt();
       
        sc.nextLine(); // Đọc bỏ ký tự Enter

        switch (choice) {
            case 1 -> {
               
                dsHang.NhapThongTinPhieuNhapHang();
               dsHang.XuatThongTinPhieuNhapHang();
                dsHang.themPhieuNhapHang(dsHang);
                }
               
            case 2 -> {
                System.out.print("Nhập mã phiếu nhập cần xoá: ");
                String maXoa = sc.nextLine();
               dsHang.xoaPhieuNhapHang(maXoa);
                }
            case 3 -> {
                System.out.print("Nhập mã phiếu nhập cần sửa: ");
                String maSua = sc.nextLine();
                dsHang.suaThongTinPhieuNhapHang(maSua);
                }
            case 4 -> {
                System.out.println("=================Bấm Enter để hiện thị phần tìm kiếm==================== ");
                String maTimKiem = sc.nextLine();
                dsHang.timKiemPhieuNhapHang(maTimKiem);
                }
            case 5 -> // Hiển thị danh sách khách hàng
                dsHang.hienThiThongTinPhieuNhapHang();
            case 6 -> 
                dsHang.hienThiTongTienPhieuNhap();
                
            case 7 -> {
                System.out.print("Nhập tên hàng cần thống kê: ");
                String tenHangThongKe = sc.nextLine();
                dsHang.thongKeTheoTenHang(tenHangThongKe);
            }
            case 8 -> {
                System.out.print("Nhập mã nhà cung cấp cần thống kê: ");
                String maNCCTK = sc.nextLine();
                dsHang.thongKeTheoNhaCungCap(maNCCTK);
            }    
            case 0 -> {
           
                System.out.println("Thoát chương trình.");
                System.exit(0);
                }
            default -> System.out.println("Chức năng không hợp lệ. Vui lòng chọn lại.");
        }
    }

 

    }




     
    
    

       
}
 