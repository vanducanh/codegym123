package services.impl;

import models.TaiKhoanNganHang;
import models.TaiKhoanThanhToan;
import models.TaiKhoanTietKiem;
import services.AccountService;
import utils.CSVUtils;
import exceptions.NotFoundBankAccountException;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AccountServiceImpl implements AccountService {
    private static final String CSV_PATH = "data/bank_accounts.csv";

    @Override
    public List<TaiKhoanNganHang> getAll() {
        List<TaiKhoanNganHang> accounts = new ArrayList<>();
        List<String> lines = CSVUtils.read(CSV_PATH);
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length == 0)
                continue;

            try {
                int id = Integer.parseInt(parts[0]);
                String code = parts[1];
                String name = parts[2];
                Date createdDate = new Date(Long.parseLong(parts[3]));

                if (parts.length == 8) {
                    double amount = Double.parseDouble(parts[4]);
                    Date depDate = new Date(Long.parseLong(parts[5]));
                    double rate = Double.parseDouble(parts[6]);
                    int term = Integer.parseInt(parts[7]);
                    accounts.add(new TaiKhoanTietKiem(id, code, name, createdDate, amount, depDate, rate, term));
                } else if (parts.length == 6) {
                    String cardNum = parts[4];
                    double balance = Double.parseDouble(parts[5]);
                    accounts.add(new TaiKhoanThanhToan(id, code, name, createdDate, cardNum, balance));
                }
            } catch (Exception e) {
                System.err.println("Error parsing line: " + line);
            }
        }
        return accounts;
    }

    @Override
    public void add(TaiKhoanNganHang account) {
        List<TaiKhoanNganHang> accounts = getAll();
        int newId = 1;
        if (!accounts.isEmpty()) {
            newId = accounts.get(accounts.size() - 1).getId() + 1;
        }
        account.setId(newId);
        accounts.add(account);
        updateFile(accounts);
    }

    @Override
    public void delete(String accountCode) throws NotFoundBankAccountException {
        List<TaiKhoanNganHang> accounts = getAll();
        boolean removed = accounts.removeIf(acc -> acc.getAccountCode().equals(accountCode));
        if (!removed) {
            throw new NotFoundBankAccountException("Tài khoản không tồn tại.");
        }
        updateFile(accounts);
    }

    @Override
    public List<TaiKhoanNganHang> search(String keyword) {
        List<TaiKhoanNganHang> all = getAll();
        List<TaiKhoanNganHang> result = new ArrayList<>();
        String lowerKey = keyword.toLowerCase();
        for (TaiKhoanNganHang acc : all) {
            if (acc.getAccountCode().toLowerCase().contains(lowerKey) ||
                    acc.getOwnerName().toLowerCase().contains(lowerKey)) {
                result.add(acc);
            }
        }
        return result;
    }

    private void updateFile(List<TaiKhoanNganHang> accounts) {
        List<String> lines = new ArrayList<>();
        for (TaiKhoanNganHang acc : accounts) {
            lines.add(acc.toCSV());
        }
        CSVUtils.write(CSV_PATH, lines);
    }
}
