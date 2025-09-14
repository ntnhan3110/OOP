import java.io.*;
import java.util.Scanner;

public class DanhSachPhong {
    private Phong[] danhSachPhong;
    private int count;
    private int maxSize;

    public DanhSachPhong(int maxSize) {
        this.maxSize = maxSize;
        danhSachPhong = new Phong[maxSize];
        count = 0;
    }

    public int getCount() {
        return count;
    }

    public Phong[] getDanhSachPhong() {
        return danhSachPhong;
    }

    // ... Các phương thức khác của lớp ...

    private void ThemPhong(Phong phong, String filename) {
        if (count == maxSize) {
            System.out.println("Danh sách đã đầy, không thể thêm phòng mới.");
            return;
        }

        GhiDuLieuVaoFile(filename, phong.GhiDuLieuVaoChuoi());
        danhSachPhong[count++] = phong;
    }

    public void DocDuLieuTuFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    // Kiểm tra xem line có chứa từ "VIP" hay không

                    Phong phong;
                    if (count < maxSize) {
                        phong = new PhongThuong();
                        phong.DocDuLieuTuChuoi(line);
                        danhSachPhong[count++] = phong;
                    } else {
                        System.out.println("Danh sách đã đầy, không thể thêm phòng mới.");
                        break;
                    }
                }
            }
            System.out.println("Đọc file " + filename + " thành công.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void DocDuLieuPhongVip(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    // Kiểm tra xem line có chứa từ "VIP" hay không

                    Phong phong;
                    if (count < maxSize) {
                        phong = new PhongVip();
                        phong.DocDuLieuTuChuoi(line);
                        danhSachPhong[count++] = phong;
                    } else {
                        System.out.println("Danh sách đã đầy, không thể thêm phòng mới.");
                        break;
                    }
                }
            }
            System.out.println("Đọc file " + filename + " thành công.");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Đã xảy ra lỗi khi đọc file " + filename);

        }
    }

    // Phương thức ghi dữ liệu vào file
    private void GhiDuLieuVaoFile(String filename, String data) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename, true))) {
            writer.println(data);
            System.out.println("Ghi file " + filename + " thành công.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Phương thức hiển thị danh sách phòng
    public void HienThiDanhSachPhong() {
        for (int i = 0; i < count; i++) {
            if (danhSachPhong[i] instanceof PhongThuong) {
                danhSachPhong[i].Xuat();
            }
        }
    }

    // Phương thức hiển thị dữ liệu từ file cho PhongVip

    // Phương thức ghi dữ liệu vào file cho PhongVip
    public void GhiDuLieuPhongVip(String filename, String data) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename, true))) {
            writer.println(data);
            System.out.println("Ghi file " + filename + " thanh cong.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void HienThiDanhSachPhongVip() {
        for (int i = 0; i < count; i++) {
            if (danhSachPhong[i] instanceof PhongVip) {
                danhSachPhong[i].Xuat();
            }
        }
    }

    public void SuaPhong(int soPhong) {
        for (int i = 0; i < count; i++) {
            if (danhSachPhong[i].getSoPhong() == soPhong) {
                danhSachPhong[i].Nhap();
                System.out.println("Sửa thông tin phòng thành công.");
                return;
            }
        }
        System.out.println("Không tìm thấy phòng có số phòng " + soPhong);
    }

    public void XoaPhong(int soPhong, String filename) {
        for (int i = 0; i < count; i++) {
            if (danhSachPhong[i].getSoPhong() == soPhong) {
                for (int j = i; j < count - 1; j++) {
                    danhSachPhong[j] = danhSachPhong[j + 1];
                }
                count--;
                CapNhatDuLieuVaoFile(filename);
                System.out.println("Xóa phòng thành công.");
                return;
            }
        }
        System.out.println("Không tìm thấy phòng có số phòng " + soPhong);
    }

    public void CapNhatDuLieuVaoFile(String filename) {
        // Ghi toàn bộ danh sách phòng vào file
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename, false))) {
            for (int i = 0; i < count; i++) {
                writer.println(danhSachPhong[i].GhiDuLieuVaoChuoi());
            }
            System.out.println("Cập nhật dữ liệu vào file " + filename + " thành công.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void CapNhatDuLieuVaoFilePhongVip(String filename) {
        // Ghi toàn bộ danh sách phòng VIP vào file
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename, false))) {
            for (int i = 0; i < count; i++) {
                if (danhSachPhong[i] instanceof PhongVip) {
                    writer.println(danhSachPhong[i].GhiDuLieuVaoChuoi());
                }
            }
            System.out.println("Cap nhat du lieu vao file " + filename + " thanh cong.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void SuaTrangThaiPhongThuong(int soPhong) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < count; i++) {
            if (danhSachPhong[i].getSoPhong() == soPhong && danhSachPhong[i] instanceof PhongThuong) {
                ((PhongThuong) danhSachPhong[i]).SuaTrangThai();
                System.out.println("Sửa trạng thái phòng thường thành công.");

                // Cập nhật dữ liệu vào file sau khi sửa trạng thái
                CapNhatDuLieuVaoFile("Thuong.txt");
                return;
            }
        }
        System.out.println("Không tìm thấy hoặc phòng có số phòng " + soPhong + " không phải là phòng thường.");
    }

    public void SuaTrangThaiPhongVip(int soPhong) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < count; i++) {
            if (danhSachPhong[i].getSoPhong() == soPhong && danhSachPhong[i] instanceof PhongVip) {
                ((PhongVip) danhSachPhong[i]).SuaTrangThai();
                System.out.println("Sửa trạng thái phòng VIP thành công.");

                // Cập nhật dữ liệu vào file sau khi sửa trạng thái
                CapNhatDuLieuVaoFile("Vip.txt");
                return;
            }
        }
        System.out.println("Không tìm thấy hoặc phòng có số phòng " + soPhong + " không phải là phòng VIP.");
    }

    public static void Menu() {
        DanhSachPhong danhSach = new DanhSachPhong(20); // Tăng kích thước mảng danhSachPhong nếu cần
        // Đọc dữ liệu từ file khi chạy chương trình
        danhSach.DocDuLieuTuFile("Thuong.txt");
        danhSach.DocDuLieuPhongVip("Vip.txt");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Thêm phòng thường");
            System.out.println("2. Thêm phòng VIP");
            System.out.println("3. Sửa thông tin phòng");
            System.out.println("4. Xóa phòng thường");
            System.out.println("5. Xóa phòng VIP");
            System.out.println("6. Cập nhập trạng thái phòng thường");
            System.out.println("7. Cập nhập trạng thái phòng VIP");
            System.out.println("8. Hiển thị danh sách phòng thường");
            System.out.println("9. Hiển thị danh sách phòng VIP");
            System.out.println("0. Thoát");

            System.out.print("Nhập lựa chọn của bạn: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    PhongThuong phongThuong = new PhongThuong();
                    phongThuong.Nhap();
                    danhSach.ThemPhong(phongThuong, "Thuong.txt");
                    break;

                case 2:
                    PhongVip phongVip = new PhongVip();
                    phongVip.Nhap();
                    danhSach.ThemPhong(phongVip, "Vip.txt");
                    break;

                case 3:
                    System.out.print("Nhập số phòng cần sửa: ");
                    int soPhongSua = scanner.nextInt();
                    danhSach.SuaPhong(soPhongSua);
                    break;

                case 4:
                    System.out.print("Nhập số phòng thường cần xóa: ");
                    int soPhongXoa = scanner.nextInt();
                    danhSach.XoaPhong(soPhongXoa, "Thuong.txt");
                    break;
                case 5:
                    System.out.print("Nhập số phòng thường cần xóa: ");
                    int soPhongXoavip = scanner.nextInt();
                    danhSach.XoaPhong(soPhongXoavip, "Vip.txt");
                    break;

                case 6:
                    System.out.print("Nhập số phòng thường cần sửa trạng thái: ");
                    int soPhongSuaTrangThai = scanner.nextInt();
                    danhSach.SuaTrangThaiPhongThuong(soPhongSuaTrangThai);
                    break;

                case 7:
                    System.out.print("Nhập số phòng VIP cần sửa trạng thái: ");
                    int soPhongSuaTrangThaiVip = scanner.nextInt();
                    danhSach.SuaTrangThaiPhongVip(soPhongSuaTrangThaiVip);
                    break;

                case 8:
                    System.out.println("Danh sách phòng thường:");
                    danhSach.HienThiDanhSachPhong();
                    break;

                case 9:
                    System.out.println("Danh sách phòng VIP:");
                    danhSach.HienThiDanhSachPhongVip();
                    break;

                case 0:
                    // Ghi dữ liệu vào file trước khi thoát
                    danhSach.CapNhatDuLieuVaoFile("Thuong.txt");
                    danhSach.CapNhatDuLieuVaoFile("Vip.txt");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng nhập lại.");
            }
        }
    }
}
