import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;
// Interface mô tả tình trạng của dịch vụ (Còn/Hết)
interface TinhTrangDichVu {
    String CON = "Con";
    String HET = "Het";
}
// Lớp trừu tượng mô tả phiếu thuê cơ bản
abstract class PhieuThue {
    private String maPhieuThue;
    // Constructor để khởi tạo mã phiếu thuê
    public PhieuThue(String maPhieuThue) {
        this.maPhieuThue = maPhieuThue;
    }
    // Phương thức trả về mã phiếu thuê
    public String getMaPhieuThue() {
        return maPhieuThue;
    }
    // Phương thức trừu tượng để tính tổng tiền, sẽ được cài đặt ở lớp con
    public abstract double tinhTongTien();
}
// Lớp mô tả chi tiết sử dụng dịch vụ
class ChiTietSuDungDichVu {
    private DichVu dichVu;
    private int soLuong;
    private String danhGia;
    private String ngaySuDung;
    // Constructor để khởi tạo chi tiết sử dụng dịch vụ
    public ChiTietSuDungDichVu(DichVu dichVu, int soLuong, String danhGia, String ngaySuDung) {
        this.dichVu = dichVu;
        this.soLuong = soLuong;
        this.danhGia = danhGia;
        this.ngaySuDung = ngaySuDung;
    }
    // Phương thức tính thành tiền
    public double tinhThanhTien() {
        return soLuong * Double.parseDouble(dichVu.getGiaDV());
    }
     // Phương thức toString để hiển thị thông tin chi tiết
    @Override
    public String toString() {
        return "MaDV: " + dichVu.getMaDv() +
                ", TenDV: " + dichVu.getTenDV() +
                ", SoLuong: " + soLuong +
                ", DanhGia: " + danhGia +
                ", NgaySuDung: " + ngaySuDung +
                ", ThanhTien: " + tinhThanhTien();
    }
}
// Lớp mô tả hóa đơn, kế thừa từ PhieuThue
class HoaDon extends PhieuThue {
    private ChiTietSuDungDichVu[] chiTietSuDungDichVus;
    // Constructor để khởi tạo hóa đơn
    public HoaDon(String maPhieuThue, ChiTietSuDungDichVu[] chiTietSuDungDichVus) {
        super(maPhieuThue);
        this.chiTietSuDungDichVus = chiTietSuDungDichVus;
    }
    // Phương thức tính tổng tiền
    @Override
    public double tinhTongTien() {
        double tongTien = 0;
        for (ChiTietSuDungDichVu chiTiet : chiTietSuDungDichVus) {
        tongTien += chiTiet.tinhThanhTien();
    }
    return tongTien;
}
}
// Lớp mô tả dịch vụ
class DichVu {
    private String maDv;
    private String tenDV;
    private String giaDV;
    private String TTDV;
    public DichVu() {
    }
    public DichVu(String maDv, String tenDV, String giaDV, String TTDV) {
        this.maDv = maDv;
        this.tenDV = tenDV;
        this.giaDV = giaDV;
        this.TTDV = TTDV;
    }
    public String getMaDv() {
        return maDv;
    }
    public void setMaDv(String maDv) {
        this.maDv = maDv;
    }
    public String getTenDV() {
        return tenDV;
    }
    public void setTenDV(String tenDV) {
        this.tenDV = tenDV;
    }
    public String getGiaDV() {
        return giaDV;
    }
    public void setGiaDV(String giaDV) {
        this.giaDV = giaDV;
    }
    public String getTTDV() {
        return TTDV;
    }
    public void setTTDV(String TTDV) {
        this.TTDV = TTDV;
    }
    // Phương thức toString để hiển thị thông tin dịch vụ
    @Override
    public String toString() {
        return "MaDV: " + maDv +
                ", TenDV: " + tenDV +
                ", GiaDV: " + giaDV +
                ", TTDV: " + TTDV;
    }
}
// Lớp chính
public class DanhSachDichVu {
    private static final String FILE_PATH = "dv.txt";
    private static Scanner scanner = new Scanner(System.in);
    // Phương thức chính
    public static void MenuDV() {
        // Đọc danh sách dịch vụ từ file
        DichVu[] danhSachDichVu = docDuLieuTuFile(FILE_PATH);
        int choice;
        do {
            System.out.println("\n====================Menu=====================");
            System.out.println("1. Xem dịch vụ sử dụng ");
            System.out.println("2. Thêm dịch vụ");
            System.out.println("3. Sửa dịch vụ");
            System.out.println("4. Xoá thông tin dịch vụ");
            System.out.println("5. Tìm dịch vụ theo mã");
            System.out.println("6. Sử dụng dịch vụ");
            System.out.println("7. In hoá đơn vào file HoaDon.txt");
            System.out.println("0. Exit");
            System.out.print("Nhap lua chon cua bạn : ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Sử dụng ký tự dòng mới
            switch (choice) {
                case 1:
                    xemDanhSachDichVu(danhSachDichVu);
                    break;
                case 2:
                    danhSachDichVu = themDichVu(danhSachDichVu);
                    break;
                case 3:
                    suaDichVu(danhSachDichVu);
                    break;
                case 4:
                    danhSachDichVu = xoaDichVu(danhSachDichVu);
                    break;
                case 5:
                    timDichVuTheoMa(danhSachDichVu);
                    break;
                case 6:
                    suDungDichVu(danhSachDichVu);
                    break;
                case 7:
                    inHoaDon();
                    break;    
                case 0:
                    System.out.println("Ket thuc.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai.");
            }
        } while (choice != 0);
        // Đóng scanner
        scanner.close();
    }
    private static String[] maPhieuThueArray = new String[100];
    private static double[] tongTienArray = new double[100];
    // Phương thức tìm vị trí của mã phiếu thuê trong mảng
    private static int timViTriMaPhieuThue(String maPhieuThue) {
        for (int i = 0; i < maPhieuThueArray.length; i++) {
            if (maPhieuThueArray[i] != null && maPhieuThueArray[i].equals(maPhieuThue)) {
                return i;
            }
        }
        return -1;
    }
    // Phương thức lấy tổng tiền từ mảng
    private static double layTongTien(String maPhieuThue) {
        int viTri = timViTriMaPhieuThue(maPhieuThue);
        if (viTri != -1) {
            return tongTienArray[viTri];
        }
        return 0.0;
    }
    // Phương thức cập nhật hoặc thêm mới thông tin vào mảng
    private static void capNhatHoacThemMoi(String maPhieuThue, double tongTien) {
        int viTri = timViTriMaPhieuThue(maPhieuThue);
        if (viTri != -1) {
            tongTienArray[viTri] = tongTien;
        } else {
            // Tìm vị trí null đầu tiên trong mảng để thêm mới
            for (int i = 0; i < maPhieuThueArray.length; i++) {
                if (maPhieuThueArray[i] == null) {
                    maPhieuThueArray[i] = maPhieuThue;
                    tongTienArray[i] = tongTien;
                    break;
                }
            }
        }
    }
    // Các phương thức mới cho menu options
    private static void xemDanhSachDichVu(DichVu[] danhSachDichVu) {
        System.out.println("Danh sach dich vu:");
        for (DichVu dv : danhSachDichVu) {
            System.out.println(dv);
        }
    }
    private static void inHoaDon() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        String ngayLap = dateFormat.format(new Date());
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nHoa don:");
        // Nhập MaHD và maPhieuThue từ bàn phím 
        System.out.print("Nhap MaHD: ");
        String maHD = scanner.nextLine();
        System.out.print("Nhap maPhieuThue: ");
        String maPhieuThue = scanner.nextLine();
        double tongTien = layTongTien(maPhieuThue);
        ghiHoaDonVaoFile(maHD, maPhieuThue, tongTien);

        System.out.println("   Tong tien SDDV: " + tongTien);
        System.out.println("   Tong cong: " + tongTien);
    }
    private static void ghiHoaDonVaoFile(String maHD, String maPhieuThue, double tongTien) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("HoaDon.txt", true))) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            String ngayLap = dateFormat.format(new Date());
    
            writer.write("MaHD: " + maHD);
            writer.newLine();
            writer.write("MaPhieuThue: " + maPhieuThue);
            writer.newLine();
            writer.write("NgayLap: " + ngayLap);
            writer.newLine();
            writer.write("TongTienDV: " + tongTien);
            writer.newLine();
            writer.write("=======================================");
            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private static void suDungDichVu(DichVu[] danhSachDichVu) {
        System.out.println("Quy khach co SDDV khong ?");
        System.out.println("1.Co");
        System.out.println("2.Khong");
        System.out.print("Nhap lua chon: ");
        int luaChon = scanner.nextInt();
        scanner.nextLine();
        if (luaChon == 1) {
            // Người dùng chọn sử dụng dịch vụ
            System.out.println("Chi tiet SDDV");
            System.out.print("Nhap maPhieuThue: ");
            String maPhieuThue = scanner.nextLine();
            double tongTien = 0; // Khởi tạo tổng tiền ban đầu
            // Kiểm tra xem mã phiếu thuê đã tồn tại trong mảng chưa
            int viTri = timViTriMaPhieuThue(maPhieuThue);
            if (viTri != -1) {
                // Nếu tồn tại, lấy tổng tiền hiện tại
                tongTien = tongTienArray[viTri];
            }
            System.out.print("Nhap so luong DV: ");
            int soLuongDichVu = scanner.nextInt();
            scanner.nextLine();
            ChiTietSuDungDichVu[] chiTietSuDungDichVus = new ChiTietSuDungDichVu[soLuongDichVu];
            for (int i = 0; i < soLuongDichVu; i++) {
                System.out.println("DV thu" + (i + 1));
                boolean found = false;
                do {
                    System.out.print("MaDV: ");
                    String maDv = scanner.nextLine();
                    DichVu dichVu = timDichVuTheoMa(danhSachDichVu, maDv);
                    if (dichVu != null) {
                        if (TinhTrangDichVu.CON.equalsIgnoreCase(dichVu.getTTDV())) {
                            System.out.print("So luong: ");
                            int soLuong = scanner.nextInt();
                            scanner.nextLine();
                            System.out.print("Danh gia: ");
                            String danhGia = scanner.nextLine();
                            System.out.print("Ngay su dung: ");
                            String ngaySuDung = scanner.nextLine();
                            ChiTietSuDungDichVu chiTietSuDungDichVu = new ChiTietSuDungDichVu(dichVu, soLuong, danhGia, ngaySuDung);
                            chiTietSuDungDichVus[i] = chiTietSuDungDichVu;
                            System.out.println("Thanh tien: " + chiTietSuDungDichVu.tinhThanhTien());
                            found = true;
                            // Cập nhật tổng tiền sau mỗi lần thêm dịch vụ
                            tongTien += chiTietSuDungDichVu.tinhThanhTien();
                        } else {
                            System.out.println("Dich vu co ma " + maDv + " da het. Vui long chon dich vu khac.");
                        }
                    } else {
                        System.out.println("Khong tim thay dich vu co ma " + maDv + ". Vui long nhap lai.");
                    }
                } while (!found);
            }
            // Hiển thị thông tin chi tiết sử dụng dịch vụ sau khi nhập
            for (ChiTietSuDungDichVu chiTiet : chiTietSuDungDichVus) {
                System.out.println(chiTiet);
            }
            // Cập nhật hoặc thêm mới thông tin tổng tiền vào mảng
            capNhatHoacThemMoi(maPhieuThue, tongTien);
            // Bổ sung lựa chọn in hóa đơn tại đây nếu cần
        } else if (luaChon == 2) {
            System.out.println("Quy khach khong su dung dich vu.");
        } else {
            System.out.println("Lua chon khong hop le. Vui long nhap 1 hoac 2.");
        }
    }
    // Phương thức đọc dữ liệu từ file và trả về mảng DichVu
    private static DichVu[] docDuLieuTuFile(String tenTep) {
        // Khởi tạo mảng chứa các đối tượng DichVu
        DichVu[] danhSachDichVu = null;
        try (BufferedReader br = new BufferedReader(new FileReader(new File(tenTep)))) {
            String line;
             // Đọc dòng đầu tiên để xác định số lượng dịch vụ
            int soLuongDichVu = demSoLuongDichVu(tenTep);
            // Khởi tạo mảng với kích thước là số lượng dịch vụ đã xác định
            danhSachDichVu = new DichVu[soLuongDichVu];
            // Biến index để theo dõi vị trí hiện tại trong mảng
            int index = 0;
            // Đọc từng dòng từ tệp tin
            while ((line = br.readLine()) != null) {
                // Tách các phần của dòng bằng dấu phẩy
                String[] parts = line.split(",");
                // Kiểm tra xem dòng có đúng định dạng không (4 phần)
                if (parts.length == 4) {
                    // Tạo đối tượng DichVu từ các phần và thêm vào mảng
                    DichVu dv = new DichVu(parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim());
                    danhSachDichVu[index++] = dv;
                }
            }
        } catch (IOException e) {
            // Xử lý nếu có lỗi khi đọc tệp tin
            e.printStackTrace();
        }
        // Trả về mảng chứa các đối tượng DichVu
        return danhSachDichVu;
    }
    // Phương thức đếm số lượng dịch vụ trong file
    private static int demSoLuongDichVu(String tenTep) throws IOException {
        int soLuong = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(new File(tenTep)))) {
            while (br.readLine() != null) {
                soLuong++;
            }
        }
        return soLuong;
    }
    private static DichVu[] themDichVu(DichVu[] danhSachDichVu) {
        Scanner scanner = new Scanner(System.in);
        // Input thông tin cho dịch vụ mới
        System.out.print("Nhập mã dịch vụ mới: ");
        String maDvMoi = scanner.nextLine();
        System.out.print("Nhập tên dịch vụ mới: ");
        String tenDvMoi = scanner.nextLine();
        System.out.print("Nhập giá dịch vụ mới: ");
        String giaDvMoi = scanner.nextLine();
        System.out.print("Nhap tình trạng dịch vụ (Con/Het): ");
        String ttDvMoi = scanner.nextLine();
        // Tạo đối tượng DichVu mới
        DichVu dichVuMoi = new DichVu(maDvMoi, tenDvMoi, giaDvMoi, ttDvMoi);
        // Thêm đối tượng mới vào mảng
        DichVu[] danhSachMoi = Arrays.copyOf(danhSachDichVu, danhSachDichVu.length + 1);
        danhSachMoi[danhSachDichVu.length] = dichVuMoi;
        // Cập nhật mảng danhSachDichVu
        danhSachDichVu = danhSachMoi;
        // Cập nhật file với thông tin mới
        ghiDuLieuVaoFile(FILE_PATH, danhSachDichVu);
    System.out.println("Dịch vụ đã được thêm thành công.^^");
        // Trả về mảng đã được cập nhật
        return danhSachDichVu;
    }
private static void suaDichVu(DichVu[] danhSachDichVu) {
    Scanner scanner = new Scanner(System.in);
    // Nhập mã dịch vụ cần sửa
    System.out.print("Nhập mã dịch vụ cần sửa: ");
    String maDvCanSua = scanner.nextLine();
    // Tìm dịch vụ trong danh sách
    DichVu dichVuCanSua = timDichVuTheoMa(danhSachDichVu, maDvCanSua);
    if (dichVuCanSua != null) {
        // Nhập thông tin mới cho dịch vụ
        System.out.print("Nhập tên dịch vụ mới: ");
        String tenDV = scanner.nextLine();
        System.out.print("Nhập giá dịch vụ mới: ");
        String giaDV = scanner.nextLine();
        System.out.print("Nhập tình trạng dịch vụ mới (Con/Het): ");
        String TTDV = scanner.nextLine();
        // Cập nhật thông tin mới cho dịch vụ
        dichVuCanSua.setTenDV(tenDV);
        dichVuCanSua.setGiaDV(giaDV);
        dichVuCanSua.setTTDV(TTDV);
        // Cập nhật file với thông tin mới
        ghiDuLieuVaoFile(FILE_PATH, danhSachDichVu);
        System.out.println("Dịch vụ đã được cập nhập thành công ! Xin chúc mừng bạn <3");
    } else {
        System.out.println("Khong tim thay DV co ma " + maDvCanSua);
    }
}
private static DichVu[] xoaDichVu(DichVu[] danhSachDichVu) {
    Scanner scanner = new Scanner(System.in);
    // Nhập mã dịch vụ cần xóa
    System.out.print("Nhập mã dịch vụ cần xoá: ");
    String maDvCanXoa = scanner.nextLine();
    // Tìm vị trí của dịch vụ trong mảng
    int index = -1;
    for (int i = 0; i < danhSachDichVu.length; i++) {
        if (danhSachDichVu[i].getMaDv().equalsIgnoreCase(maDvCanXoa)) {
            index = i;
            break;
        }
    }
    // Xóa dịch vụ khỏi mảng
    if (index != -1) {
        DichVu[] danhSachMoi = new DichVu[danhSachDichVu.length - 1];
        System.arraycopy(danhSachDichVu, 0, danhSachMoi, 0, index);
        System.arraycopy(danhSachDichVu, index + 1, danhSachMoi, index, danhSachDichVu.length - index - 1);
        // Cập nhật file với thông tin mới
        ghiDuLieuVaoFile(FILE_PATH, danhSachMoi);
        System.out.println("DV da duoc xoa.");
        // Trả về mảng đã được cập nhật
        return danhSachMoi;
    } else {
        System.out.println("Khong tim thay DV trong danh sach.");
        // Trả về mảng không thay đổi
        return danhSachDichVu;
    }
}
    private static void timDichVuTheoMa(DichVu[] danhSachDichVu) {
        Scanner scanner = new Scanner(System.in);
        // Nhập mã dịch vụ cần tìm
        System.out.print("Nhap maDV can tim: ");
        String maDvCanTim = scanner.nextLine();
        // Tìm dịch vụ trong danh sách
        DichVu dichVuTim = timDichVuTheoMa(danhSachDichVu, maDvCanTim);
        if (dichVuTim != null) {
            System.out.println("Thong tin cua DV:");
            System.out.println(dichVuTim);
        } else {
            System.out.println("Khong tim thay Dv co ma " + maDvCanTim);
        }
    }
    private static void ghiDuLieuVaoFile(String filePath, DichVu[] danhSachDichVu) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (DichVu dv : danhSachDichVu) {
                // Ghi thông tin của mỗi dịch vụ vào file
                writer.write(dv.getMaDv() + "," + dv.getTenDV() + "," + dv.getGiaDV() + "," + dv.getTTDV());
                writer.newLine();
            }
        } catch (IOException e) {
            // Xử lý nếu có lỗi khi ghi vào file
            e.printStackTrace();
        }
    }
    // Phương thức tìm dịch vụ theo mã
    private static DichVu timDichVuTheoMa(DichVu[] danhSachDichVu, String maDv) {
        for (DichVu dv : danhSachDichVu) {
            if (dv.getMaDv().equalsIgnoreCase(maDv)) {
                return dv;
            }
        }
        return null;
    }
}
