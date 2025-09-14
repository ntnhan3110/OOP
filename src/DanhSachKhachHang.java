import java.io.*;
import java.util.Scanner;
public class DanhSachKhachHang  {
    private  String maKH;
    private String Ho;
    private String Ten;
    private String CMND;
    private String DiaChi;
    private String SDT;
    private String maPhong;

    private static Scanner sc = new Scanner(System.in);
    // Constructor
       private static final int MAX = 100; // Số lượng tối đa của khách hàng
        private  DanhSachKhachHang[] danhSachKhachHang;
        private int sl;
       
        public DanhSachKhachHang() {
            this.danhSachKhachHang = new DanhSachKhachHang[MAX];
            this.sl = 0; // số lượng khách hàng
        }
   
    public DanhSachKhachHang(String maKH, String Ho, String Ten, String CMND, String DiaChi, String SDT,String maPhong) {
        this.maKH = maKH;
        this.Ho =Ho;
        this.Ten = Ten;
        this.CMND =CMND;
        this.DiaChi = DiaChi;
        this.SDT = SDT;
        this.maPhong = maPhong;
    }
    public void NhapThongTin() {
        System.out.println("===========Nhập Thông Tin Khách Hàng=================");
        System.out.println("Nhap ma khach hang: ");
        maKH = sc.nextLine();
        System.out.println("Nhap Ho:");
        Ho = sc.nextLine();
        System.out.println("Nhap Ten: ");
        Ten = sc.nextLine();
        System.out.println("Nhap chung minh thu (CCCD/CMND): ");
        CMND = sc.nextLine();
        System.out.println("Nhap dia chi khach hang: ");
        DiaChi = sc.nextLine();
        System.out.println("Nhap so dien thoai: ");
        SDT = sc.nextLine();
        System.out.println("Nhập mã phòng: ");
        maPhong = sc.nextLine();
    }
    
    public void XuatThongTinKhach() {
        System.out.println("\n\t\t\t\t\t==================XUẤT THÔNG TIN KHÁCH HÀNG========================");
        System.out.println("==========================================================================================================================================================");
        System.out.printf("| %-8s | %-28s | %-10s | %-15s | %-35s | %-15s | %-8s |\n", "MÃ KH", "HỌ VÀ TÊN LÓT CỦA KHÁCH HÀNG", "TÊN", "CMND", "ĐỊA CHỈ", "SĐT","PHÒNG");
        System.out.printf("| %-8s | %-28s | %-10s | %-15s | %-35s | %-15s | %-8s |\n", maKH, Ho ,Ten, CMND, DiaChi, SDT,maPhong );
        System.out.println("==========================================================================================================================================================");
    }
    
    // SETTER
    public void setMaKH(String MaKH) {
        this.maKH = MaKH;
    }
    public void setHo(String Ho) {
        this.Ho = Ho;
    }
    public void setTen (String Ten) {
        this.Ten = Ten;
    }
    public void setCMND (String CMND) {
        this.CMND = CMND;
    }
    public void setDiaChi (String DiaChi) {
        this.DiaChi = DiaChi;
    }
    public void setSDT (String SDT) {
        this.SDT = SDT;
    }
    public void setmaPhong(String maPhong){
        this.maPhong = maPhong;
    }
    //GETTER
    public String getMaKH () {
        return maKH;
    }
    public String getHo () {
        return Ho;
    }
    public String getTen () {
        return Ten;
    }
    public String getCMND() {
        return CMND;
    }
    public String getDiaChi() {
        return DiaChi;
    }
    public String getSDT() {
        return SDT;
    }
    public String getmaPhong() {
        return maPhong;
    }
   
     
        

        public void themKhachHang( DanhSachKhachHang dskh) {
           
              if (sl < MAX) {
                danhSachKhachHang[sl] = dskh;
                sl++; 
                ghiVaoFile("khachhang.txt"); 

            } else {
                System.out.println("Danh sách khách hàng đã đầy. Không thể thêm mới.");
   
        }
          
    }          
         public  int timViTriKhachHang(String maKH) {
            
            for (int i = 0; i < sl; i++) {
                if (danhSachKhachHang[i].getMaKH().equals(maKH)) {
                    return i;
                }
            }
            return -1; // Trả về -1 nếu không tìm thấy
        }
 
        public void xoaKhachHang(String maKH) {
           
            int viTri = timViTriKhachHang(maKH);
            if (viTri != -1) {
                for (int i = viTri; i < sl - 1; i++) {
                    danhSachKhachHang[i] = danhSachKhachHang[i + 1];
                }
                danhSachKhachHang[sl - 1] = null;
                    sl--;
                System.out.println("Xoá thông tin khách hàng thành công.");
                // Ghi lại vào file sau khi xoá
                ghiVaoFile("KhachHang.txt");
            } else {
                System.out.println("Không tìm thấy khách hàng có mã " + maKH);
            }
        }
       
        public void suaThongTinKhachHang(String maKH) {
            int viTri = timViTriKhachHang(maKH);
            if (viTri != -1) {
                 DanhSachKhachHang khachHangCanSua = danhSachKhachHang[viTri];
                // Thực hiện các thay đổi
                System.out.print("Nhập mã mới: ");
                khachHangCanSua.setMaKH(sc.nextLine());
                System.out.print("Nhập họ mới: ");
                khachHangCanSua.setHo(sc.nextLine());
                System.out.print("Nhập tên mới: ");
                khachHangCanSua.setTen(sc.nextLine());
                System.out.print("Nhập CMND mới: ");
                khachHangCanSua.setCMND(sc.nextLine());
                System.out.print("Nhập địa chỉ mới: ");
                khachHangCanSua.setDiaChi(sc.nextLine());
                System.out.print("Nhập số điện thoại mới: ");
                khachHangCanSua.setSDT(sc.nextLine());
                System.out.println("Nhập phòng cần thay đổi: ");
                khachHangCanSua.setmaPhong(sc.nextLine());
                  System.out.println("\n\t\t\t\t\t=======THÔNG TIN KHÁCH HÀNG=======");
                System.out.println("====================================================================================================================================================================================================================================");
                System.out.printf("| %-8s | %-35s | %-10s | %-15s | %-35s | %-15s | %-8s |\n", "MÃ KH", "HỌ VÀ TÊN CỦA KHÁCH HÀNG", "TÊN", "CMND", "ĐỊA CHỈ", "SĐT","PHÒNG");
                System.out.printf("| %-8s | %-35s | %-10s | %-15s | %-35s | %-15s | %-8s |\n",
                        khachHangCanSua.getMaKH(),
                        khachHangCanSua.getHo(),
                        khachHangCanSua.getTen(), 
                        khachHangCanSua.getCMND(),
                        khachHangCanSua.getDiaChi(),
                        khachHangCanSua.getSDT(),
                        khachHangCanSua.getmaPhong());
                System.out.println("=========================================================================================================================================================================================================================================");
                System.out.println("Sửa thông tin khách hàng thành công.");

                // ko format thì System.out.println("MÃ KH: " + khachHangCanSua.getMaKH());
                // Cập nhật thông tin trong file
                ghiVaoFile("khachhang.txt");
            } else {
                System.out.println("Không tìm thấy khách hàng có mã " + maKH);
            }
        } 
         public void timKiemTheoMaKhachHang(String maKH) {
            boolean found = false;
            for (int i = 0; i < sl; i++) {
                DanhSachKhachHang dskh = danhSachKhachHang[i];
                if (dskh != null && dskh.getMaKH().equalsIgnoreCase(maKH)) {
                    hienThiThongTinKhachHang(dskh);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("Không tìm thấy khách hàng có mã " +maKH);
            }
        }
        
        public void timKiemTheoHoKhachHang(String ho) {
            boolean found = false;
            for (int i = 0; i < sl; i++) {
                DanhSachKhachHang dskh = danhSachKhachHang[i];
            if (dskh != null && dskh.getHo().equalsIgnoreCase(ho)) {
                    hienThiThongTinKhachHang(dskh);
                    found = true;
                }
            }
            if (!found) {
                System.out.println("Không tìm thấy khách hàng có họ " + ho);
            }
        }
            
        public void timKiemTheoTenKhachHang(String ten) {
            boolean found = false;
            ten = ten.trim(); // Chuẩn hóa chuỗi nhập vào
            for (int i =0; i< sl; i++) {
                DanhSachKhachHang dskh = danhSachKhachHang[i];
                if(dskh != null && dskh.getTen().equalsIgnoreCase(ten)) {
                    hienThiThongTinKhachHang(dskh);
                    found =true;
                }
            }
            if (!found) {
                System.out.println("Không tìm thấy khách hàng có tên " +ten);
            }
        }
        
        public void timKiemKhachHang(String maKH) {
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
                    timKiemTheoMaKhachHang(maTimKiem);
                    break;
                case 2:
                    System.out.print("Nhập Họ cần tìm kiếm: ");
                    String hoTimKiem = sc.nextLine();
                    timKiemTheoHoKhachHang(hoTimKiem);
                    break;
                case 3:
                    System.out.print("Nhập Tên cần tìm kiếm: ");
                    String tenTimKiem = sc.nextLine();
                    timKiemTheoTenKhachHang(tenTimKiem);
                    break;
                default:
                    System.out.println("Loại tìm kiếm không hợp lệ.");
            }
        }
        // Chỉ hiển thị phần tìm theo họ, tên, mã của khách hàng
        private void hienThiThongTinKhachHang(DanhSachKhachHang dskh) {
            System.out.println("\n\t\t\t\t\t=======THÔNG TIN KHÁCH HÀNG=======");
            System.out.println("==========================================================================================================================================================");
            System.out.printf("| %-8s | %-15s | %-10s | %-15s | %-35s | %-15s | %-8s |\n", "MÃ KH", "HỌ", "TÊN", "CMND", "ĐỊA CHỈ", "SĐT","PHÒNG");
System.out.println("==========================================================================================================================================================");
        
            if (dskh != null) {
                System.out.printf("| %-8s | %-15s | %-10s | %-15s | %-35s | %-15s | %-8s |\n",
                        dskh.getMaKH(),
                        dskh.getHo(),
                        dskh.getTen(),
                        dskh.getCMND(),
                        dskh.getDiaChi(),
                        dskh.getSDT(),
                        dskh.getmaPhong());
                System.out.println("==========================================================================================================================================================");
            }
        }

         public DanhSachKhachHang[] getDanhSachKhachHang() {
            return danhSachKhachHang;
        }

        //Xuất toàn bộ thông tin của khách hàng
        public void hienThiThongTinKhachHang() {
            System.out.println("\n\t\t\t==================DANH SÁCH KHÁCH HÀNG======================");

            System.out.println("==========================================================================================================================================");
            System.out.printf("| %-8s | %-15s | %-10s | %-15s | %-35s | %-15s | %-8s |\n", "MÃ KH", "HỌ", "TÊN", "CMND", "ĐỊA CHỈ", "SĐT","PHÒNG");
            for (DanhSachKhachHang dskh : danhSachKhachHang) {
                if (dskh != null) {
                    System.out.println("=======================================================================================================================================");
                    System.out.printf("| %-8s | %-15s | %-10s | %-15s | %-35s | %-15s | %-8s |\n",
                            dskh.getMaKH(),
                            dskh.getHo(),
                            dskh.getTen(),
                            dskh.getCMND(),
                            dskh.getDiaChi(),
                            dskh.getSDT(),
                            dskh.getmaPhong());
                    System.out.println("=======================================================================================================================================");
                }
            }
        }
         

        public void docTuFile(String tenFile) { //file khachhang.txt
            try (Scanner fileScanner = new Scanner(new File(tenFile))) {
                danhSachKhachHang = new DanhSachKhachHang[MAX];
                sl = 0;
        
                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine();
                    String[] tokens = line.split(",");
                    if (tokens.length >= 7) {
                        DanhSachKhachHang dskh = new DanhSachKhachHang(
                                tokens[0],
                                tokens[1],
                                tokens[2],
                                tokens[3],
                                tokens[4],
                                tokens[5],
                                tokens[6]
                        );
                        themKhachHang(dskh);
                    } else {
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
                    DanhSachKhachHang dskh = danhSachKhachHang[i];
                    writer.println(dskh.getMaKH() + "," +
                            dskh.getHo() + "," +
                           dskh.getTen() + "," +
                            dskh.getCMND() + "," +
                            dskh.getDiaChi() + "," +
                            dskh.getSDT() +"," +
                           dskh.getmaPhong());

                }
            } catch (IOException e) {
                System.err.println("Lỗi khi ghi vào file: " + tenFile);
            }
        }   
        
     public static void MenuKH() {
       
       DanhSachKhachHang dskh = new DanhSachKhachHang();

       dskh.docTuFile("KhachHang.txt");
         // Hiển thị menu
    while (true) {
        System.out.println("============================MENU KHÁCH HÀNG=============================");
        System.out.println("|\t1. Nhấn phím 1 để thêm khách hàng                              |");
        System.out.println("|\t2. Nhấn phím 2 để xoá thông tin khách hàng                     |");
        System.out.println("|\t3. Nhấn phím 3 để sửa thông tin khách hàng                     |");
        System.out.println("|\t4. Nhấn phím 4 để tìm kiếm thông tin khách hàng                |");
        System.out.println("|\t5. Nhấn phím 5 để hiển thị danh sách khách hàng                |");
        System.out.println("|\t0. Thoát                                                       |");
        System.out.println("=======================================================================");
         System.out.print("Mời bạn (nhập) lựa chọn: "); 
          int choice = sc.nextInt();
       
        sc.nextLine(); // Đọc bỏ ký tự Enter

        switch (choice) {
            case 1:
               
                dskh.NhapThongTin();
                dskh.XuatThongTinKhach();
                dskh.themKhachHang(dskh);
                break;
               
            case 2:
                System.out.print("Nhập mã khách hàng cần xoá: ");
                String maXoa = sc.nextLine();
               dskh.xoaKhachHang(maXoa);
                break;
            case 3:

                System.out.print("Nhập mã khách hàng cần sửa: ");
                String maSua = sc.nextLine();
               dskh.suaThongTinKhachHang(maSua);
                break;
            case 4:
                System.out.println("=================Bấm Enter để hiện thị phần tìm kiếm==================== ");
                String maTimKiem = sc.nextLine();
               dskh.timKiemKhachHang(maTimKiem);
                break;
            case 5:
                // Hiển thị danh sách khách hàng
                dskh.hienThiThongTinKhachHang();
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