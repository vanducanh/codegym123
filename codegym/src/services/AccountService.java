package services;

import models.TaiKhoanNganHang;
import exceptions.NotFoundBankAccountException;
import java.util.List;

public interface AccountService {
    void add(TaiKhoanNganHang account);

    void delete(String accountCode) throws NotFoundBankAccountException;

    List<TaiKhoanNganHang> getAll();

    List<TaiKhoanNganHang> search(String keyword);
}
