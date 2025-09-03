public class SinhVien {
    
    private String maSv;
    private String hoTen;
    private int tuoi;

    
    private static int soLuong = 0;

    
    public SinhVien() {
        soLuong++; 
    }

    
    public SinhVien(String maSv, String hoTen, int tuoi) {
        this.maSv = maSv;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        soLuong++;
    }


    public void setThongTin(String maSv, String hoTen, int tuoi) {
        this.maSv = maSv;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
    }

    
    public void hienThiThongTin() {
        System.out.println("Mã SV: " + maSv);
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Tuổi: " + tuoi);
        System.out.println("----------------------");
    }


    public static void hienThiSoLuong() {
        System.out.println("Tổng số sinh viên đã tạo: " + soLuong);
    }

    
    public static void main(String[] args) {
        SinhVien sv1 = new SinhVien("SV01", "Dang Hoang Long", 19);
        SinhVien sv2 = new SinhVien("SV02", "Vi Thi", 18);

        sv1.hienThiThongTin();
        sv2.hienThiThongTin();

        
        SinhVien.hienThiSoLuong();
    }
}
