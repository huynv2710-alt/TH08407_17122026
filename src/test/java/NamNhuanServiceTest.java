import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NamNhuanServiceTest {

    private NamNhuanService service;

    @BeforeEach
    public void setUp() {
        service = new NamNhuanService();
    }


    @Test
    public void HL_namNhuan_2024() {

        assertTrue(service.kiemTraNamNhuan(2024));
    }

    @Test
    public void HL_namNhuan_2020() {

        assertTrue(service.kiemTraNamNhuan(2020));
    }


    @Test
    public void HL_khongNhuan_bien1() {

        assertFalse(service.kiemTraNamNhuan(1));
    }

    @Test
    public void HL_khongNhuan_1900() {

        assertFalse(service.kiemTraNamNhuan(1900));
    }

    @Test
    public void HL_khongNhuan_bien9999() {
        assertFalse(service.kiemTraNamNhuan(9999));
    }


    @Test
    public void KHL_am() {

        assertThrows(IllegalArgumentException.class, () -> service.kiemTraNamNhuan(-2020));
    }
}


