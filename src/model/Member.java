package model;

import java.util.Date;

public class Member extends User implements Observer {

    private String accountStatus;
    private Date   expiredVIP;

    public Member() {}

    public Member(int id, String email, String password, String accountStatus, Date expiredVIP) {
        super(id, email, password);
        this.accountStatus = accountStatus;
        this.expiredVIP    = expiredVIP;
    }

    public void upgradeVIP() {
        this.accountStatus = "VIP";
        System.out.println("VIP upgraded for: " + email);
    }

    // ── Observer implementation ──
    @Override
    public void update(String notification) {
        System.out.println("[" + email + "] Notification: " + notification);
    }

    public String getAccountStatus()              { return accountStatus; }
    public void   setAccountStatus(String s)      { this.accountStatus = s; }
    public Date   getExpiredVIP()                  { return expiredVIP; }
    public void   setExpiredVIP(Date d)            { this.expiredVIP = d; }

    @Override
    public String toString() {
        return "Member{id=" + id + ", email='" + email + "', status='" + accountStatus + "'}";
    }
}
