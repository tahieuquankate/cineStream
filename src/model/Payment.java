package model;
import java.util.Date;

public class Payment {
    private int    id;
    private Date   paymentDate;
    private int    price;
    private String service;

    public Payment() {}
    public Payment(int id, Date paymentDate, int price, String service) {
        this.id = id; this.paymentDate = paymentDate;
        this.price = price; this.service = service;
    }

    public int    getId()                       { return id; }
    public void   setId(int id)                 { this.id = id; }
    public Date   getPaymentDate()              { return paymentDate; }
    public void   setPaymentDate(Date d)        { this.paymentDate = d; }
    public int    getPrice()                    { return price; }
    public void   setPrice(int p)               { this.price = p; }
    public String getService()                  { return service; }
    public void   setService(String s)          { this.service = s; }

    @Override public String toString() {
        return "Payment{id=" + id + ", price=" + price + ", service='" + service + "'}";
    }
}
