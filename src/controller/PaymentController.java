package controller;

import model.Member;
import model.Payment;
import model.PaymentStrategy;

import java.util.Date;

public class PaymentController {

    private static final int[] PRICES    = {50000, 120000, 400000};
    private static final String[] LABELS = {"1 month", "3 months", "1 year"};

    /**
     * Process VIP upgrade using the chosen payment strategy.
     * packageIndex: 0 = 1month, 1 = 3months, 2 = 1year
     */
    public Payment processVIPUpgrade(Member member, int packageIndex, PaymentStrategy strategy) {
        int price = PRICES[packageIndex];
        System.out.println("Processing VIP upgrade: " + LABELS[packageIndex] + " = " + price + " VND");
        boolean ok = strategy.pay(price);
        if (ok) {
            member.upgradeVIP();
            Payment payment = new Payment(0, new Date(), price, "VIP-" + LABELS[packageIndex]);
            System.out.println("Payment recorded: " + payment);
            return payment;
        }
        System.out.println("Payment failed.");
        return null;
    }
}
