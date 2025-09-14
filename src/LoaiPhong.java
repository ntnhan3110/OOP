public class LoaiPhong {
    private int maLoai;
    private String tenLoai;
    private int soLuong;
    private Phong phong;

    public LoaiPhong(int maLoai, String tenLoai, int soLuong, Phong phong) {
        this.maLoai = maLoai;
        this.tenLoai = tenLoai;
        this.soLuong = soLuong;
        this.phong = phong;
    }

    // Các phương thức getter và setter

    public int getMaLoai() {
        return maLoai;
    }

    public void setMaLoai(int maLoai) {
        this.maLoai = maLoai;
    }

    public String getTenLoai() {
        return tenLoai;
    }

    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public Phong getPhong() {
        return phong;
    }

    public void setPhong(Phong phong) {
        this.phong = phong;
    }

    // Các phương thức khác nếu cần
}
