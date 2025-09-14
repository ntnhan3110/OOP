import java.io.Serializable;
import java.util.Scanner;

public class PhongVip extends Phong implements Serializable {
    private String MayLanh;
    private String MayGame;
    private LoaiPhong loaiPhongVip;

    public PhongVip() {
        super();
        MayLanh = "Toshiba";
        MayGame = "PS5";
    }

    public PhongVip(int SoPhong, String MaLoai, String TinhTrang, double DienTich, double DonGia,
            String MayLanh, String MayGame) {
        super(SoPhong, MaLoai, TinhTrang, DienTich, DonGia);
        this.MayLanh = MayLanh;
        this.MayGame = MayGame;
    }

    public LoaiPhong getLoaiPhongVip() {
        return loaiPhongVip;
    }

    public void setLoaiPhongVip(LoaiPhong loaiPhongVip) {
        this.loaiPhongVip = loaiPhongVip;
    }

    @Override
    public void Nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap So phong: ");
        this.setSoPhong(sc.nextInt());
        sc.nextLine(); // Tiêu diệt newline
        System.out.print("Nhap Ma loai: ");
        this.setMaLoai(sc.nextLine());
        System.out.print("Nhap Tinh trang: ");
        this.setTinhTrang(sc.nextLine());
        System.out.print("Nhap Dien tich: ");
        this.setDienTich(sc.nextDouble());
        System.out.print("Nhap Don gia: ");
        this.setDonGia(sc.nextDouble());
    }

  
    @Override
    public void Xuat() {
        System.out.println("|================================================================================================|");
        System.out.printf("| %-8s | %-8s | %-10s | %-15s | %-8s | %-13s |%-15s |\n", "Số phòng", "Mã Loại", "Tình trạng", "Diện tích", "Đơn giá", "Máy lạnh", "Máy chơi game"); 
        System.out.println("|================================================================================================|");
        System.out.printf("| %-8s | %-8s | %-10s | %-15s | %-8s | %-13s |%-15s |\n",
                this.getSoPhong(),
                this.getMaLoai(),
                this.getTinhTrang(),
                this.getDienTich(),
                this.getDonGia(),
                this.MayLanh,
                this.MayGame
                );
        System.out.println("|================================================================================================|");
    }

    public void SuaTrangThai() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap tinh trang moi: ");
        this.setTinhTrang(sc.nextLine());
    }
    // public void XoaPhong(String filename)
    // {
    //     super.XoaPhong();
    //     CapNhatDuLieuVaoFile(filename);
    // }

    @Override
    public String GhiDuLieuVaoChuoi() {
        return String.format("%s,%s,%s,%.2f,%.2f,%s,%s",
                this.getSoPhong(), this.getMaLoai(), this.getTinhTrang(), this.getDienTich(), this.getDonGia(),
                this.MayLanh, this.MayGame);
    }

    @Override
    public void DocDuLieuTuChuoi(String chuoi) {
        String[] parts = chuoi.split(",");
        this.setSoPhong(Integer.parseInt(parts[0]));
        this.setMaLoai(parts[1]);
        this.setTinhTrang(parts[2]);
        this.setDienTich(Double.parseDouble(parts[3]));
        this.setDonGia(Double.parseDouble(parts[4]));

        // Kiểm tra kiểu dữ liệu trước khi chuyển đổi
        if (parts.length >= 7) {
            try {
                this.MayLanh = parts[5];
                this.MayGame = parts[6];
            } catch (NumberFormatException e) {
                // Xử lý ngoại lệ hoặc bỏ qua nếu máy lạnh và máy chơi game không phải là số
                this.MayLanh = "Toshiba";
                this.MayGame = "PS5";
            }
        } else {
            this.MayLanh = "Toshiba"; // Nếu không có thông tin, mặc định là Toshiba
            this.MayGame = "PS5"; // Mặc định là PS5
        }
    }

}