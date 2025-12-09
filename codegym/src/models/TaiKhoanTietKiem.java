package models;

import java.util.Date;

public class TaiKhoanTietKiem extends TaiKhoanNganHang {
    private double depositAmount;
    private Date depositDate;
    private double interestRate;
    private int term;

    public TaiKhoanTietKiem(int id, String accountCode, String ownerName, Date creationDate, double depositAmount,
            Date depositDate, double interestRate, int term) {
        super(id, accountCode, ownerName, creationDate);
        this.depositAmount = depositAmount;
        this.depositDate = depositDate;
        this.interestRate = interestRate;
        this.term = term;
    }

    public double getDepositAmount() {
        return depositAmount;
    }

    public void setDepositAmount(double depositAmount) {
        this.depositAmount = depositAmount;
    }

    public Date getDepositDate() {
        return depositDate;
    }

    public void setDepositDate(Date depositDate) {
        this.depositDate = depositDate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getTerm() {
        return term;
    }

    public void setTerm(int term) {
        this.term = term;
    }

    @Override
    public String showInfo() {
        return String.format(
                "Tài khoản Tiết kiệm [ID=%d, Mã=%s, Tên=%s, Ngày tạo=%s, Tiền gửi=%.2f, Ngày gửi=%s, Lãi suất=%.2f, Kỳ hạn=%d]",
                id, accountCode, ownerName, creationDate, depositAmount, depositDate, interestRate, term);
    }

    @Override
    public String toCSV() {
        return id + "," + accountCode + "," + ownerName + "," + creationDate.getTime() + "," +
                depositAmount + "," + depositDate.getTime() + "," + interestRate + "," + term;
    }
}
