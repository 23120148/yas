package com.yas.tax.viewmodel.error;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

class ErrorVmTest {

    @Test
    void testErrorVmFullConstructor() {
        // Test hàm khởi tạo có 4 tham số: ErrorVm(String, String, String, List)
        String code = "404";
        String message = "Not Found";
        String description = "Resource not found";
        List<String> details = new ArrayList<>();
        details.add("Detail 1");

        ErrorVm errorVm = new ErrorVm(code, message, description, details);

        // Kiểm tra xem đối tượng có được tạo ra không
        assertNotNull(errorVm);
    }

    @Test
    void testErrorVmShortConstructor() {
        // Test hàm khởi tạo có 3 tham số: ErrorVm(String, String, String)
        String code = "500";
        String message = "Internal Server Error";
        String description = "Something went wrong";

        ErrorVm errorVm = new ErrorVm(code, message, description);

        // Kiểm tra xem đối tượng có được tạo ra không
        assertNotNull(errorVm);
    }
}