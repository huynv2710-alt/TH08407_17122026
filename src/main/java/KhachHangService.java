import java.util.ArrayList;
import java.util.List;

public class KhachHangService {

    private final List<KhachHang> danhSach = new ArrayList<>();

    public boolean them(KhachHang kh) {
        if (kh == null) {
            throw new IllegalArgumentException("Khách hàng không được null");
        }

        //  các trường không được để trống
        if (kh.getMaKH() == null || kh.getMaKH().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã Không được để trống");
        }

        if (kh.getHoTen() == null || kh.getHoTen().trim().isEmpty()) {
            throw new IllegalArgumentException("Ho ten khong duoc de trong");
        }

        if (kh.getHangThanhVien() == null || kh.getHangThanhVien().trim().isEmpty()) {
            throw new IllegalArgumentException("Hang thanh vien k dc de trong");
        }


        if (kh.getDiemTichLuy() < 0 || kh.getDiemTichLuy() > 10000) {
            throw new IllegalArgumentException("Điểm tích lũy phải từ 0 đến 10000");
        }

        return danhSach.add(kh);
    }
}
