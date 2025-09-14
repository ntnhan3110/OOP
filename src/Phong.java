import java.io.Serializable;
import java.util.Scanner;

public abstract class Phong implements Serializable {
    protected int SoPhong;
    protected String TinhTrang, MaLoai;
    protected double DienTich, DonGia;
    public transient Scanner sc = new Scanner(System.in);

    // Constructors
    public Phong() {
        SoPhong = 0;
        TinhTrang = "";
        MaLoai = "";
        DienTich = 0;
        DonGia = 0;
    }

    public Phong(int SoPhong, String MaLoai, String TinhTrang, double DienTich, double DonGia) {
        this.SoPhong = SoPhong;
        this.TinhTrang = TinhTrang;
        this.MaLoai = MaLoai;
        this.DienTich = DienTich;
        this.DonGia = DonGia;
    }

    public abstract void Nhap();

    public abstract void Xuat();

    public abstract void DocDuLieuTuChuoi(String data);

    public abstract String GhiDuLieuVaoChuoi();

    public int getSoPhong() {
        return SoPhong;
    }

    public void setSoPhong(int soPhong) {
        SoPhong = soPhong;
    }

    public String getTinhTrang() {
        return TinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        TinhTrang = tinhTrang;
    }

    public String getMaLoai() {
        return MaLoai;
    }

    public void setMaLoai(String maLoai) {
        MaLoai = maLoai;
    }

    public double getDienTich() {
        return DienTich;
    }

    public void setDienTich(double dienTich) {
        DienTich = dienTich;
    }

    public double getDonGia() {
        return DonGia;
    }

    public void setDonGia(double donGia) {
        DonGia = donGia;
    }
}
