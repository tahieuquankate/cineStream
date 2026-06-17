package model;

/**
 * VisaPayment — thanh toán qua thẻ Visa.
 * Có xác thực số thẻ, ngày hết hạn, CVV.
 * Nếu thông tin sai → trả về false (thanh toán thất bại).
 */
public class VisaPayment implements PaymentStrategy {

    private String cardNumber; // Số thẻ (16 chữ số)
    private String expiry;     // Ngày hết hạn (MM/YY)
    private String cvv;        // Mã bảo mật (3 chữ số)

    /** Constructor không tham số — dùng khi chưa có thông tin thẻ */
    public VisaPayment() {}

    /** Constructor đầy đủ thông tin thẻ */
    public VisaPayment(String cardNumber, String expiry, String cvv) {
        this.cardNumber = cardNumber;
        this.expiry     = expiry;
        this.cvv        = cvv;
    }

    /**
     * Thực hiện thanh toán qua thẻ Visa.
     * Kiểm tra hợp lệ: số thẻ 16 chữ số, CVV 3 chữ số, ngày hết hạn đúng định dạng.
     */
    @Override
    public boolean pay(int amount) {
        System.out.println("[VisaPayment] Đang xử lý " + amount + " VND...");

        // Nếu chưa có thông tin thẻ → từ chối
        if (cardNumber == null || cardNumber.isEmpty()) {
            System.out.println("[VisaPayment] ❌ Chưa nhập thông tin thẻ!");
            return false;
        }
        // Kiểm tra số thẻ (đúng 16 chữ số)
        if (!cardNumber.replaceAll("\\s","").matches("\\d{16}")) {
            System.out.println("[VisaPayment] ❌ Số thẻ không hợp lệ!");
            return false;
        }
        // Kiểm tra CVV (đúng 3 chữ số)
        if (cvv == null || !cvv.matches("\\d{3}")) {
            System.out.println("[VisaPayment] ❌ CVV không hợp lệ!");
            return false;
        }
        // Kiểm tra ngày hết hạn (MM/YY)
        if (expiry == null || !expiry.matches("(0[1-9]|1[0-2])/\\d{2}")) {
            System.out.println("[VisaPayment] ❌ Ngày hết hạn không đúng định dạng MM/YY!");
            return false;
        }
        System.out.println("[VisaPayment] ✅ Thanh toán Visa thành công!");
        return true;
    }

    public void setCardNumber(String c) { this.cardNumber = c; }
    public void setExpiry(String e)     { this.expiry = e; }
    public void setCvv(String c)        { this.cvv = c; }
}
