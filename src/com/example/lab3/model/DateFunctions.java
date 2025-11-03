package com.example.lab3.model;

public class DateFunctions {

    // Hàm kiểm tra năm nhuận (Leap Year)
    private static boolean isLeap(short year) {
        // Dựa trên flowchart: (Year Mod 400) = 0 HOẶC ((Year Mod 4) = 0 VÀ (Year Mod 100) != 0)
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    /**
     * PUBLIC FUNCTION DaysInMonth(Year, Month) As Byte
     * Trả về số ngày trong tháng. Trả về 0 nếu tháng không hợp lệ.
     */
    public static byte DaysInMonth(short year, byte month) {
        // Dựa trên flowchart
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31; // 31 ngày
            case 4:
            case 6:
            case 9:
            case 11:
                return 30; // 30 ngày
            case 2: // Tháng Hai (kiểm tra năm nhuận)
                if (isLeap(year)) {
                    return 29;
                } else {
                    return 28;
                }
            default:
                return 0; // Invalid month (Flowchart: Error, invalid month -> Return 0)
        }
    }

    /**
     * PUBLIC FUNCTION IsValidDate(Year: Short, Month: Byte, Day: Byte) As Boolean
     * Kiểm tra tính hợp lệ của ngày tháng năm (Dựa trên flowchart).
     */
    public static boolean IsValidDate(short year, byte month, byte day) {
        // 1. Kiểm tra Tháng (Month >= 1 And Month <= 12 ?)
        if (month < 1 || month > 12) {
            return false; // Invalid month -> Return False
        }

        // 2. Kiểm tra Ngày (Day >= 1 ?)
        if (day < 1) {
            return false; // Day cannot be below 1 -> Return False
        }

        // 3. Kiểm tra Ngày so với số ngày tối đa trong tháng
        // Flowchart: Day <= DaysInMonth(Year, Month) ?
        byte maxDays = DaysInMonth(year, month);

        if (day <= maxDays) {
            return true; // Valid date -> Return True
        } else {
            return false; // Day exceeds max days in month -> Return False
        }
    }
}