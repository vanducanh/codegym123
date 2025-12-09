package models;

import java.util.Date;

public abstract class TaiKhoanNganHang {
    protected int id;
    protected String accountCode;
    protected String ownerName;
    protected Date creationDate;

    public TaiKhoanNganHang(int id, String accountCode, String ownerName, Date creationDate) {
        this.id = id;
        this.accountCode = accountCode;
        this.ownerName = ownerName;
        this.creationDate = creationDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAccountCode() {
        return accountCode;
    }

    public void setAccountCode(String accountCode) {
        this.accountCode = accountCode;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public abstract String showInfo();
    public abstract String toCSV();
}
