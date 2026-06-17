package model;

/**
 * MomoPayment — thanh toán qua ví điện tử Momo.
 * Yêu cầu số điện thoại Momo hợp lệ (10 chữ số, bắt đầu bằng 0).
 * Nếu số điện thoại sai → trả về false (thanh toán thất bại).
 */
public class MomoPayment implements PaymentStrategy {

    private String phoneNumber; // Số điện thoại Momo

    /** Constructor không tham số */
    public MomoPayment() {}

    /** Constructor với số điện thoại */
    public MomoPayment(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Thực hiện thanh toán qua Momo.
     * Kiểm tra: số điện thoại 10 chữ số, bắt đầu bằng 0.
     */
    @Override
    public boolean pay(int amount) {
        System.out.println("[MomoPayment] Đang xử lý " + amount + " VND...");

        // Nếu chưa có số điện thoại → từ chối
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            System.out.println("[MomoPayment] ❌ Chưa nhập số điện thoại Momo!");
            return false;
        }
        // Kiểm tra số điện thoại hợp lệ
        if (!phoneNumber.matches("0\\d{9}")) {
            System.out.println("[MomoPayment] ❌ Số điện thoại không hợp lệ!");
            return false;
        }
        System.out.println("[MomoPayment] ✅ Thanh toán Momo thành công!");
        return true;
    }

    public void setPhoneNumber(String p) { this.phoneNumber = p; }
}
