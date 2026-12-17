public class NamNhuanService {

    public boolean kiemTraNamNhuan(int nam) {
        if (nam < 1 || nam > 9999) {
            throw new IllegalArgumentException("Năm phải nằm trong khoang từ 1 đến 999");
        }

        if (nam % 400 == 0 || (nam % 4 == 0 && nam % 100 != 0)) {
            return true;
        }

        return false;
    }
}
