package com.example.lab3.controller;

import com.example.lab3.model.DateFunctions;

public class DTCController {

    /**
     * Kiểm tra ngày tháng. Trả về thông báo thành công/thất bại hoặc lỗi.
     * @return Chuỗi chứa kết quả (Bắt đầu bằng "Error:" nếu là lỗi).
     */
    public String checkDate(String dayStr, String monthStr, String yearStr) {
        try {
            // === 1. KIỂM TRA ĐỊNH DẠNG (FORMAT CHECK - FIGURE 5) ===
            int day = Integer.parseInt(dayStr.trim());
            int month = Integer.parseInt(monthStr.trim());
            int year = Integer.parseInt(yearStr.trim());

            // Ép kiểu về đúng kiểu dữ liệu của Model (để đảm bảo kiểu dữ liệu phù hợp)
            short sYear = (short) year;
            byte bMonth = (byte) month;
            byte bDay = (byte) day;

            // === 2. KIỂM TRA PHẠM VI (RANGE CHECK - FIGURE 6) ===

            // Kiểm tra sơ bộ Day (0 < Day <= 31)
            if (bDay <= 0 || bDay > 31) {
                return "Error: Input data for Day is out of range!";
            }

            // Kiểm tra sơ bộ Month (0 < Month <= 12)
            if (bMonth <= 0 || bMonth > 12) {
                return "Error: Input data for Month is out of range!";
            }

            // === 3. KIỂM TRA LOGIC (VALIDITY CHECK - FIGURE 7) ===
            if (DateFunctions.IsValidDate(sYear, bMonth, bDay)) {
                // Hợp lệ: "dd/mm/yyyy is correct date time!"
                return String.format("%d/%d/%d is correct date time!", bDay, bMonth, sYear);
            } else {
                // Không hợp lệ: "dd/mm/yyyy is NOT correct date time!"
                return String.format("%d/%d/%d is NOT correct date time!", bDay, bMonth, sYear);
            }

        } catch (NumberFormatException e) {
            // Lỗi khi parse Int (Input data is incorrect format)
            return "Error: Input data is incorrect format (must be numbers)!";
        }
    }
}