import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class KhachHangServiceTest {

    private KhachHangService service;

    @BeforeEach
    public void setUp() {

        service = new KhachHangService();
    }


    @Test
    public void HL_them_bien0() {
        KhachHang kh = new KhachHang("KH01", "VHuy", 25, 0, "Dong");
        assertTrue(service.them(kh));
    }

    @Test
    public void HL_them_canBien1() {
        KhachHang kh = new KhachHang("KH02", "VHuy", 25, 1, "Dong");
        assertTrue(service.them(kh));
    }

    @Test
    public void HL_them_giua5000() {
        KhachHang kh = new KhachHang("KH03", "VHuy", 25, 5000, "Vang");
        assertTrue(service.them(kh));
    }

    @Test
    public void HL_them_canBien9999() {
        KhachHang kh = new KhachHang("KH04", "VHuy", 25, 9999, "Kim Cuong");
        assertTrue(service.them(kh));
    }

    @Test
    public void KHL_them_bienAm1() {
        KhachHang kh = new KhachHang("KH05", "VHuy", 25, -1, "Dong");
        assertThrows(IllegalArgumentException.class, () -> service.them(kh));
    }

    @Test
    public void KHL_them_bien10001() {
        KhachHang kh = new KhachHang("KH06", "VHuy", 25, 10001, "Dong");
        assertThrows(IllegalArgumentException.class, () -> service.them(kh));
    }

    @Test
    public void KHL_them_detronghoten() {
        KhachHang kh = new KhachHang("KH07", "", 25, 100, "Dong");
        assertThrows(IllegalArgumentException.class, () -> service.them(kh));
    }

}
