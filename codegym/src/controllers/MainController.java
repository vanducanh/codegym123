package controllers;

import exceptions.NotFoundBankAccountException;
import models.TaiKhoanNganHang;
import models.TaiKhoanThanhToan;
import models.TaiKhoanTietKiem;
import services.AccountService;
import services.impl.AccountServiceImpl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class MainController {
    private static final Scanner scanner = new Scanner(System.in);
    private static final AccountService accountService = new AccountServiceImpl();
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- QUẢN LÝ TÀI KHOẢN NGÂN HÀNG ---");
            System.out.println("1. Thêm mới tài khoản");
            System.out.println("2. Xóa tài khoản");
            System.out.println("3. Xem danh sách tài khoản");
            System.out.println("4. Tìm kiếm tài khoản");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        addNewAccount();
                        break;
                    case 2:
                        deleteAccount();
                        break;
                    case 3:
                        viewAllAccounts();
                        break;
                    case 4:
                        searchAccounts();
                        break;
                    case 5:
                        System.out.println("Đang thoát...");
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Lỗi nhập liệu. Vui lòng nhập số.");
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }

    private static void addNewAccount() {
        System.out.println("\n--- THÊM MỚI TÀI KHOẢN ---");
        System.out.println("1. Tài khoản Tiết kiệm");
        System.out.println("2. Tài khoản Thanh toán");
        System.out.print("Chọn loại tài khoản: ");

        try {
            int type = Integer.parseInt(scanner.nextLine());
            if (type != 1 && type != 2) {
                System.out.println("Lựa chọn không hợp lệ.");
                return;
            }

            String code = getStringInput("Nhập Mã tài khoản: ");
            String name = getStringInput("Nhập Tên chủ tài khoản: ");
            Date createdDate = new Date();

            if (type == 1) {
                double amount = getPositiveDouble("Nhập Số tiền gửi tiết kiệm: ");
                Date depositDate = getDateInput("Nhập Ngày gửi tiết kiệm (dd/MM/yyyy): ");
                double rate = getPositiveDouble("Nhập Lãi suất: ");
                int term = getPositiveInt("Nhập Kỳ hạn (tháng): ");

                TaiKhoanTietKiem acc = new TaiKhoanTietKiem(0, code, name, createdDate, amount, depositDate, rate,
                        term);
                accountService.add(acc);
            } else {
                String cardNum = getStringInput("Nhập Số thẻ: ");
                double balance = getPositiveDouble("Nhập Số tiền trong tài khoản: ");

                TaiKhoanThanhToan acc = new TaiKhoanThanhToan(0, code, name, createdDate, cardNum, balance);
                accountService.add(acc);
            }
            System.out.println("Thêm mới thành công.");
        } catch (NumberFormatException e) {
            System.out.println("Định dạng số không hợp lệ.");
        }
    }

    private static void deleteAccount() {
        System.out.println("\n--- XÓA TÀI KHOẢN ---");
        String code = getStringInput("Nhập Mã tài khoản cần xóa: ");

        try {

            List<TaiKhoanNganHang> found = accountService.search(code);

            TaiKhoanNganHang target = null;

            for (TaiKhoanNganHang acc : accountService.getAll()) {
                if (acc.getAccountCode().equals(code)) {
                    target = acc;
                    break;
                }
            }

            if (target == null) {
                throw new NotFoundBankAccountException("Tài khoản không tồn tại.");
            }

            System.out.print("Tìm thấy tài khoản: " + target.showInfo() + "\nBạn có chắc chắn muốn xóa? (Yes/No): ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("Yes")) {
                accountService.delete(code);
                System.out.println("Đã xóa tài khoản và cập nhật danh sách.");
            } else {
                System.out.println("Đã hủy thao tác xóa.");
            }

        } catch (NotFoundBankAccountException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    private static void viewAllAccounts() {
        System.out.println("\n--- DANH SÁCH TÀI KHOẢN ---");
        List<TaiKhoanNganHang> list = accountService.getAll();
        if (list.isEmpty()) {
            System.out.println("Không có tài khoản nào.");
        } else {
            for (TaiKhoanNganHang acc : list) {
                System.out.println(acc.showInfo());
            }
        }
    }

    private static void searchAccounts() {
        System.out.println("\n--- TÌM KIẾM TÀI KHOẢN ---");
        String keyword = getStringInput("Nhập Mã hoặc Tên để tìm kiếm: ");
        List<TaiKhoanNganHang> result = accountService.search(keyword);
        if (result.isEmpty()) {
            System.out.println("Không tìm thấy tài khoản nào phù hợp.");
        } else {
            for (TaiKhoanNganHang acc : result) {
                System.out.println(acc.showInfo());
            }
        }
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine();
        while (input.trim().isEmpty()) {
            System.out.print("Trường này không được để trống. " + prompt);
            input = scanner.nextLine();
        }
        return input;
    }

    private static double getPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double val = Double.parseDouble(scanner.nextLine());
                if (val > 0)
                    return val;
                System.out.println("Giá trị phải là số dương.");
            } catch (NumberFormatException e) {
                System.out.println("Số không hợp lệ.");
            }
        }
    }

    private static int getPositiveInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = Integer.parseInt(scanner.nextLine());
                if (val > 0)
                    return val;
                System.out.println("Giá trị phải là số dương.");
            } catch (NumberFormatException e) {
                System.out.println("Số không hợp lệ.");
            }
        }
    }

    private static Date getDateInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine();
                dateFormat.setLenient(false);
                return dateFormat.parse(input);
            } catch (ParseException e) {
                System.out.println("Định dạng ngày không hợp lệ (dd/MM/yyyy).");
            }
        }
    }
}
