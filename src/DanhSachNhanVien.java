import java.io.*;
import java.util.Scanner;
public class DanhSachNhanVien  {
    private  String maNV;
    private String Ho;
    private String Ten;
    private String ngayvaolam;
    private String DiaChi;
    private String SDT;
    private String ChucVu;

    private static Scanner sc = new Scanner(System.in);
  
        private static final int MAX_NHAN_VIEN = 100;
        private  DanhSachNhanVien[] danhSachNhanVien;
        private int sl;
         // Constructor
       public  DanhSachNhanVien() {
        this.danhSachNhanVien = new DanhSachNhanVien[MAX_NHAN_VIEN];
            this.sl = 0; 
    }
      
    public DanhSachNhanVien(String maNV, String Ho, String Ten, String ngayvaolam, String DiaChi, String SDT,String ChucVu) {
        this.maNV = maNV;
        this.Ho =Ho;
        this.Ten = Ten;
        this.ngayvaolam =ngayvaolam;
        this.DiaChi = DiaChi;
        this.SDT = SDT;
        this.ChucVu = ChucVu;
    }
    public void NhapThongTinNhanVien() {
        System.out.println("===========Nhập Thông Tin Nhân Viên=================");
        System.out.println("Nhap ma nhan vien: ");
        maNV = sc.nextLine();
        System.out.println ("Nhap Ho:");
        Ho = sc.nextLine();
        System.out.println("Nhap Ten: ");
        Ten = sc.nextLine();
        System.out.println("Nhap ngay vao lam(dd/mm/yyyy): ");
        ngayvaolam = sc.nextLine();
        System.out.println("Nhap dia chi nhan vien: ");
        DiaChi = sc.nextLine();
        System.out.println("Nhap so dien thoai: ");
        SDT = sc.nextLine();
        System.out.println("Nhap chuc vu: ");
        ChucVu = sc.nextLine();
       
    }
    public void XuatThongTinNhanVien() {
        System.out.println("\n\t\t\t\t\t==================XUẤT THÔNG TIN NHÂN VIÊN========================");
        System.out.println("==========================================================================================================================================================");
        System.out.printf("| %-8s | %-28s | %-10s | %-15s | %-35s | %-15s | %-8s |\n", "MÃ NV", "HỌ VÀ TÊN LÓT CỦA KHÁCH HÀNG", "TÊN", "NGAY VAO LAM", "ĐỊA CHỈ", "SĐT","CHUC VU");
        System.out.printf("| %-8s | %-28s | %-10s | %-15s | %-35s | %-15s | %-8s |\n", maNV, Ho ,Ten, ngayvaolam, DiaChi, SDT,ChucVu );
        System.out.println("==========================================================================================================================================================");
    }
    
    // SETTER
    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }
    public void setHo(String Ho) {
        this.Ho = Ho;
    }
    public void setTen (String Ten) {
        this.Ten = Ten;
    }
    public void setNVL (String ngayvaolam) {
        this.ngayvaolam = ngayvaolam;
    }
    public void setDiaChi (String DiaChi) {
        this.DiaChi = DiaChi;
    }
    public void setSDT (String SDT) {
        this.SDT = SDT;
    }
    public void setChucVu(String ChucVu){
        this.ChucVu = ChucVu;
    }
    //GETTER
    public String getMaNV () {
        return maNV;
    }
    public String getHo () {
        return Ho;
    }
    public String getTen () {
        return Ten;
    }
    public String getNVL() {
        return ngayvaolam;
    }
    public String getDiaChi() {
        return DiaChi;
    }
    public String getSDT() {
        return SDT;
    }
    public String getChucVu() {
        return ChucVu;
    }
 
  
    
        public void themNhanVien( DanhSachNhanVien nhanVien) {
           
              if (sl < MAX_NHAN_VIEN) {
                danhSachNhanVien[sl] = nhanVien;
                sl++; 
                ghiVaoFile("nhanvien.txt"); // Thêm dòng này để cập nhật thông tin vào file ngay sau khi thêm nhan vien

            } else {
                System.out.println("Danh sách nhân viên đã đầy. Không thể thêm mới.");
   
        }
          
    }
       
        public void xoaNhanVien(String maNV) {
           
            int viTri = timViTriNhanVien(maNV);
            if (viTri != -1) {
                for (int i = viTri; i < sl - 1; i++) {
                    danhSachNhanVien[i] = danhSachNhanVien[i + 1];
                }
                danhSachNhanVien[sl - 1] = null;
                    sl--;
                System.out.println("Xoá thông tin nhân viên thành công.");
                // Ghi lại vào file sau khi xoá
                ghiVaoFile("nhanvien.txt");
            } else {
                System.out.println("Không tìm thấy nhân viên có mã " + maNV);
            }
        }
       
        public void suaThongTinNhanVien(String maNV) {
            int viTri = timViTriNhanVien(maNV);
            if (viTri != -1) {
                 DanhSachNhanVien khachHangCanSua = danhSachNhanVien[viTri];
                // Thực hiện các thay đổi
                System.out.print("Nhập mã mới: ");
                khachHangCanSua.setMaNV(sc.nextLine());
                System.out.print("Nhập họ mới: ");
                khachHangCanSua.setHo(sc.nextLine());
                System.out.print("Nhập tên mới: ");
                khachHangCanSua.setTen(sc.nextLine());
                System.out.print("Nhập NVL moi: ");
                khachHangCanSua.setNVL(sc.nextLine());
                System.out.print("Nhập địa chỉ mới: ");
                khachHangCanSua.setDiaChi(sc.nextLine());
                System.out.print("Nhập số điện thoại mới: ");
                khachHangCanSua.setSDT(sc.nextLine());
                System.out.println("Nhập chuc vu: ");
                khachHangCanSua.setChucVu(sc.nextLine());
                  System.out.println("\n\t\t\t\t\t=======THÔNG TIN NHÂN VIÊN=======");
                System.out.println("====================================================================================================================================================================================================================================");
                System.out.printf("| %-8s | %-35s | %-10s | %-15s | %-35s | %-15s | %-8s |\n", "MÃ NV", "HỌ VÀ TÊN CỦA NHAN VIEN", "TÊN", "NGAY VAO LAM", "ĐỊA CHỈ", "SĐT","CHUC VU");
                System.out.printf("| %-8s | %-35s | %-10s | %-15s | %-35s | %-15s | %-8s |\n",
                        khachHangCanSua.getMaNV(),
                        khachHangCanSua.getHo(),
                        khachHangCanSua.getTen(), // Sửa ở đây để thêm tên vào cột TÊN
                        khachHangCanSua.getNVL(),
                        khachHangCanSua.getDiaChi(),
                        khachHangCanSua.getSDT(),
                        khachHangCanSua.getChucVu());
                System.out.println("=========================================================================================================================================================================================================================================");
                
                System.out.println("Sửa thông tin nhân viên thành công.");
        
                // Cập nhật thông tin trong file
                ghiVaoFile("nhanvien.txt");
            } else {
                System.out.println("Không tìm thấy nhân viên có mã " + maNV);
            }
        } 
         public void timKiemTheoMaNhanVien(String maNV) {
            boolean found = false;
            for (int i = 0; i < sl; i++) {
                DanhSachNhanVien dsnv = danhSachNhanVien[i];
                if (dsnv != null && dsnv.getMaNV().equalsIgnoreCase(maNV)) {
                    hienThiThongTinNhanVien(dsnv);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("Không tìm thấy nhân viên có mã " +maNV);
            }
        }
        
        public void timKiemTheoHoNhanVien(String ho) {
            boolean found = false;
            for (int i = 0; i < sl; i++) {
                DanhSachNhanVien dsnv = danhSachNhanVien[i];
            if (dsnv != null && dsnv.getHo().equalsIgnoreCase(ho)) {
                    hienThiThongTinNhanVien(dsnv);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("Không tìm thấy nhân viên có họ " + ho);
            }
        }
            
        public void timKiemTheoTenNhanVien(String ten) {
            boolean found = false;
            ten = ten.trim(); // Chuẩn hóa chuỗi nhập vào
            for (int i =0; i< sl; i++) {
                DanhSachNhanVien dsnv = danhSachNhanVien[i];
                if(dsnv != null && dsnv.getTen().equalsIgnoreCase(ten)) {
                    hienThiThongTinNhanVien(dsnv);
                    found =true;
                }
            }
            if (!found) {
                System.out.println("Không tìm thấy nhân viên có tên " +ten);
            }
        }
        
        public void timKiemNhanVien(String maNV) {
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
                    System.out.print("Nhập Họ cần tìm kiếm: ");
                    String hoTimKiem = sc.nextLine();
                    timKiemTheoHoNhanVien(hoTimKiem);
                    break;
                case 3:
                    System.out.print("Nhập Tên cần tìm kiếm: ");
                    String tenTimKiem = sc.nextLine();
                    timKiemTheoTenNhanVien(tenTimKiem);
                    break;
                default:
                    System.out.println("Loại tìm kiếm không hợp lệ.");
            }
        }
        // Chỉ hiển thị phần tìm theo họ, tên, mã của khách hàng
        private void hienThiThongTinNhanVien(DanhSachNhanVien nhanVien) {
            System.out.println("\n\t\t\t\t\t=======THÔNG TIN NHÂN VIÊN=======");
            System.out.println("==========================================================================================================================================================");
            System.out.printf("| %-8s | %-15s | %-10s | %-15s | %-35s | %-15s | %-8s |\n", "MÃ NV", "HỌ", "TÊN", "NGAY VAO LAM", "ĐỊA CHỈ", "SĐT","CHUC VU");
System.out.println("==========================================================================================================================================================");
        
            if (nhanVien != null) {
                System.out.printf("| %-8s | %-15s | %-10s | %-15s | %-35s | %-15s | %-8s |\n",
                        nhanVien.getMaNV(),
                        nhanVien.getHo(),
                        nhanVien.getTen(),
                        nhanVien.getNVL(),
                        nhanVien.getDiaChi(),
                        nhanVien.getSDT(),
                        nhanVien.getChucVu());
                System.out.println("==========================================================================================================================================================");
            }
        }
       
            private int timViTriNhanVien(String maNV) {
            
            for (int i = 0; i < sl; i++) {
                if (danhSachNhanVien[i].getMaNV().equals(maNV)) {
                    return i;
                }
            }
            return -1; // Trả về -1 nếu không tìm thấy
        }
         public DanhSachNhanVien[] getDanhSachNhanVien() {
            return danhSachNhanVien;
        }

        //Xuất toàn bộ thông tin của khách hàng
        public void hienThiThongTinNhanVien() {
            System.out.println("\n\t\t\t==================DANH SÁCH NHÂN VIÊN======================");

            System.out.println("==========================================================================================================================================================");
            System.out.printf("| %-8s | %-15s | %-10s | %-15s | %-35s | %-15s | %-8s |\n", "MÃ NV", "HỌ", "TÊN", "NGAY VAO LAM", "ĐỊA CHỈ", "SĐT","CHUC VU");
            for (DanhSachNhanVien dsnv : danhSachNhanVien) {
                if (dsnv != null) {
                    System.out.println("==========================================================================================================================================================");
                    System.out.printf("| %-8s | %-15s | %-10s | %-15s | %-35s | %-15s | %-8s |\n",
                            dsnv.getMaNV(),
                            dsnv.getHo(),
                            dsnv.getTen(),
                            dsnv.getNVL(),
                            dsnv.getDiaChi(),
                            dsnv.getSDT(),
                            dsnv.getChucVu());
                    System.out.println("==========================================================================================================================================================");
                }
            }
        }
         

        public void docTuFile(String tenFile) {
            try (Scanner fileScanner = new Scanner(new File(tenFile))) {
                danhSachNhanVien = new DanhSachNhanVien[MAX_NHAN_VIEN];
                sl = 0;
        
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    String[] tokens = line.split(",");
        
                    // Ensure that the array has enough elements before accessing them
                    if (tokens.length >= 7) {
                        DanhSachNhanVien dsnv = new DanhSachNhanVien(
                                tokens[0],
                                tokens[1],
                                tokens[2],
                                tokens[3],
                                tokens[4],
                                tokens[5],
                                tokens[6]
                        );
                        themNhanVien(dsnv);
                    } else {
                        // Handle the case where the line does not contain enough tokens
                        System.out.println(line);
                    }
                }
            } catch (FileNotFoundException e) {
                System.err.println("Không tìm thấy file NhanVien.txt: " + tenFile);
            }
        }
        
        public void ghiVaoFile(String tenFile) {
            try (PrintWriter writer = new PrintWriter(new FileWriter(tenFile))) {
                for (int i = 0; i < sl; i++) {
                    DanhSachNhanVien dsnv = danhSachNhanVien[i];
                    writer.println(dsnv.getMaNV() + "," +
                            dsnv.getHo() + "," +
                            dsnv.getTen() + "," +
                            dsnv.getNVL() + "," +
                            dsnv.getDiaChi() + "," +
                            dsnv.getSDT() +"," +
                            dsnv.getChucVu());

                }
            } catch (IOException e) {
                System.err.println("Lỗi khi ghi vào file NhanVien.txt: " + tenFile);
            }
        }   
      
     public static void MenuNV() {
       
        DanhSachNhanVien dsnv = new DanhSachNhanVien();
        dsnv.docTuFile("NhanVien.txt");
         // Hiển thị menu
    while (true) {
        System.out.println("============================MENU NHÂN VIÊN=============================");
        System.out.println("|\t1. Nhấn phím 1 để thêm nhân viên                               |");
        System.out.println("|\t2. Nhấn phím 2 để xoá thông tin nhân viên                      |");
        System.out.println("|\t3. Nhấn phím 3 để sửa thông tin nhân viên                      |");
        System.out.println("|\t4. Nhấn phím 4 để tìm kiếm thông tin nhân viên                 |");
        System.out.println("|\t5. Nhấn phím 5 để hiển thị danh sách nhân viên                 |");
        System.out.println("|\t0. Thoát                                                       |");
        System.out.println("=======================================================================");
         System.out.print("Mời bạn (nhập) lựa chọn: "); 
          int choice = sc.nextInt();
       
        sc.nextLine(); // Đọc bỏ ký tự Enter

        switch (choice) {
            case 1:
                dsnv.NhapThongTinNhanVien();
                dsnv.XuatThongTinNhanVien();
                dsnv.themNhanVien(dsnv);
                break;
               
            case 2:
                System.out.print("Nhập mã nhân viên  cần xoá: ");
                String maXoa = sc.nextLine();
                dsnv.xoaNhanVien(maXoa);
                break;
            case 3:

                System.out.print("Nhập mã nhân viên  cần sửa: ");
                String maSua = sc.nextLine();
                dsnv.suaThongTinNhanVien(maSua);
                break;
            case 4:
                System.out.println("=================Bấm Enter để hiện thị phần tìm kiếm==================== ");
                String maTimKiem = sc.nextLine();
                dsnv.timKiemNhanVien(maTimKiem);
                break;
            case 5:
                // Hiển thị danh sách khách hàng
                dsnv.hienThiThongTinNhanVien();
            break;
                
            case 0:
                // quanLyKhachHang.ghiVaoFile("khachhang.txt");
                System.out.println("Thoát chương trình.");
                System.exit(0);
                break;
            default:
                System.out.println("Chức năng không hợp lệ. Vui lòng chọn lại.");
                break;
        }
    }
     
    }
       
}