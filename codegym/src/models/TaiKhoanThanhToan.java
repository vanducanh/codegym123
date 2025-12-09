package models;

import java.util.Date;

public class TaiKhoanThanhToan extends TaiKhoanNganHang {
    private String cardNumber;
    private double accountBalance;

    public TaiKhoanThanhToan(int id, String accountCode, String ownerName, Date creationDate, String cardNumber,
            double accountBalance) {
        super(id, accountCode, ownerName, creationDate);
        this.cardNumber = cardNumber;
        this.accountBalance = accountBalance;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    @Override
    public String showInfo() {
        return String.format("Tài khoản Thanh toán [ID=%d, Mã=%s, Tên=%s, Ngày tạo=%s, Số thẻ=%s, Số dư=%.2f]",
                id, accountCode, ownerName, creationDate, cardNumber, accountBalance);
    }

    @Override
    public String toCSV() {
        return id + "," + accountCode + "," + ownerName + "," + creationDate.getTime() + "," +
                cardNumber + "," + accountBalance;
    }
}
