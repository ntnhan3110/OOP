import java.io.Serializable;
import java.util.Scanner;

public class PhongThuong extends Phong implements Serializable {
    private int Phuthuphongdon;
    private LoaiPhong loaiPhongThuong;

    public PhongThuong() {
        super();
        Phuthuphongdon = 0;
    }

    public PhongThuong(int SoPhong, String MaLoai, String TinhTrang, double DienTich, double DonGia,
            int Phuthuphongdon) {
        super(SoPhong, MaLoai, TinhTrang, DienTich, DonGia);
        this.Phuthuphongdon = Phuthuphongdon;
    }

   
    public LoaiPhong getLoaiPhongThuong() {
        return loaiPhongThuong;
    }

    public void setLoaiPhongThuong(LoaiPhong loaiPhongThuong) {
        this.loaiPhongThuong = loaiPhongThuong;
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
        System.out.print("Nhap Phu thu phong don: ");
        this.Phuthuphongdon = sc.nextInt();
    }

    @Override
    public void Xuat() {
        System.out.println("|================================================================================================|");
        System.out.printf("| %-8s | %-8s | %-10s | %-15s | %-8s | %-13s |\n", "Số phòng", "Mã Loại", "Tình trạng", "Diện tích", "Đơn giá", "Phụ thu PHÒNG"); 
        System.out.println("|================================================================================================|");
        System.out.printf("| %-8s | %-8s | %-10s | %-15s | %-8s | %-13s |\n",
                this.getSoPhong(),
                this.getMaLoai(),
                this.getTinhTrang(),
                this.getDienTich(),
                this.getDonGia(),
                this.Phuthuphongdon
                );
        System.out.println("|================================================================================================|");
    }
    
    

    public void SuaTrangThai() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap tinh trang moi: ");
        this.setTinhTrang(sc.nextLine());
    }

    @Override
    public String GhiDuLieuVaoChuoi() {
        return String.format("%d,%s,%s,%.2f,%.2f,%d",
                this.getSoPhong(), this.getMaLoai(), this.getTinhTrang(), this.getDienTich(), this.getDonGia(),
                this.Phuthuphongdon);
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
        try {
            // Thử chuyển đổi thành số, nếu không thành công, gán giá trị mặc định
            this.Phuthuphongdon = Integer.parseInt(parts[5]);
        } catch (NumberFormatException e) {
            // Xử lý ngoại lệ hoặc bỏ qua nếu không phải là số
            this.Phuthuphongdon = 0;
        }
    }

}
