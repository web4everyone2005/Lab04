package com.example.lab3.tests;

import com.example.lab3.model.DateFunctions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("LAB 3: Automation Test With JUnit for DateFunctions")
public class DateFunctionsTest {

    // --- TEST CODE CHO DaysInMonth FUNCTION ---

    @Test
    @DisplayName("DaysInMonth_Valid: Kiem tra cac truong hop 31, 30, 28, 29 ngay")
    void testDaysInMonth_Valid() {
        // Tháng 31 (Tháng 1)
        assertEquals(31, DateFunctions.DaysInMonth((short) 2023, (byte) 1));
        // Tháng 30 (Tháng 4)
        assertEquals(30, DateFunctions.DaysInMonth((short) 2023, (byte) 4));
        // Tháng 28 (Năm không nhuận: 2023)
        assertEquals(28, DateFunctions.DaysInMonth((short) 2023, (byte) 2));
        // Tháng 29 (Năm nhuận: 2024)
        assertEquals(29, DateFunctions.DaysInMonth((short) 2024, (byte) 2));
    }

    @Test
    @DisplayName("DaysInMonth_Boundary: Kiem tra nam nhuan dac biet (2000, 1900)")
    void testDaysInMonth_LeapYearBoundary() {
        // Năm nhuận (chia hết cho 400)
        assertEquals(29, DateFunctions.DaysInMonth((short) 2000, (byte) 2));
        // Năm không nhuận (chia hết cho 100 nhưng không 400)
        assertEquals(28, DateFunctions.DaysInMonth((short) 1900, (byte) 2));
    }

    @Test
    @DisplayName("DaysInMonth_Abnormal: Kiem tra thang khong hop le (0, 13)")
    void testDaysInMonth_Invalid() {
        assertEquals(0, DateFunctions.DaysInMonth((short) 2023, (byte) 13));
        assertEquals(0, DateFunctions.DaysInMonth((short) 2023, (byte) 0));
    }

    // --- TEST CODE CHO CheckDate (IsValidDate) FUNCTION ---
    // (Áp dụng một số Test Cases quan trọng từ Matrix)

    @Test
    @DisplayName("UNITC001: 29/2/2000 (Boundary - Ngay cuoi cung cua thang nhuan)")
    void testIsValidDate_UNITC001() {
        assertTrue(DateFunctions.IsValidDate((short) 2000, (byte) 2, (byte) 29));
    }

    @Test
    @DisplayName("UNITC004: 29/0/2023 (Abnormal - Thang khong hop le)")
    void testIsValidDate_UNITC004() {
        assertFalse(DateFunctions.IsValidDate((short) 2023, (byte) 0, (byte) 29));
    }

    @Test
    @DisplayName("UNITC005: 31/12/2023 (Boundary - Ngay cuoi cung cua nam)")
    void testIsValidDate_UNITC005() {
        assertTrue(DateFunctions.IsValidDate((short) 2023, (byte) 12, (byte) 31));
    }

    @Test
    @DisplayName("UNITC012: 30/2/2023 (Abnormal - Ngay vuot qua so ngay toi da (28) cua thang 2)")
    void testIsValidDate_UNITC012() {
        assertFalse(DateFunctions.IsValidDate((short) 2023, (byte) 2, (byte) 30));
    }

    @Test
    @DisplayName("UNITC015: 31/6/2023 (Abnormal - Ngay vuot qua so ngay toi da (30) cua thang 6)")
    void testIsValidDate_UNITC015() {
        assertFalse(DateFunctions.IsValidDate((short) 2023, (byte) 6, (byte) 31));
    }

    // Thêm một trường hợp kiểm tra Ngày < 1 (Day cannot be below 1)
    @Test
    @DisplayName("Abnormal: Ngay = 0")
    void testIsValidDate_DayZero() {
        assertFalse(DateFunctions.IsValidDate((short) 2023, (byte) 6, (byte) 0));
    }
}