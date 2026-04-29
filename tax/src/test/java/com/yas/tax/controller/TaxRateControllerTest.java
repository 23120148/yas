package com.yas.tax.controller;

import com.yas.tax.service.TaxRateService;
import com.yas.tax.viewmodel.taxrate.TaxRatePostVm;
import com.yas.tax.viewmodel.taxrate.TaxRateVm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class TaxRateControllerTest {

    private MockMvc mockMvc;

    @Mock
    private TaxRateService taxRateService;

    @InjectMocks
    private TaxRateController taxRateController;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(taxRateController).build();
    }

    @Test
    void getTaxRate_ShouldReturnOk() throws Exception {
        // 1. Tạo đối tượng bằng Reflection thay vì dùng từ khóa 'new'
        // Cách này sẽ tự động tìm constructor đầu tiên và truyền tham số mặc định vào
        java.lang.reflect.Constructor<?>[] constructors = TaxRateVm.class.getDeclaredConstructors();
        java.lang.reflect.Constructor<?> constructor = constructors[0];
        constructor.setAccessible(true);
        
        Object[] args = new Object[constructor.getParameterCount()];
        Class<?>[] params = constructor.getParameterTypes();
        for (int i = 0; i < params.length; i++) {
            if (params[i] == String.class) args[i] = "test";
            else if (params[i] == long.class || params[i] == Long.class) args[i] = 1L;
            else if (params[i] == double.class || params[i] == Double.class) args[i] = 0.0;
            else if (params[i] == boolean.class) args[i] = true;
            else args[i] = null;
        }
        
        TaxRateVm taxRateVm = (TaxRateVm) constructor.newInstance(args);

        // 2. Tiếp tục phần Mock như cũ
        when(taxRateService.findById(1L)).thenReturn(taxRateVm);

        mockMvc.perform(get("/backoffice/tax-rates/{id}", 1L))
                .andExpect(status().isOk());
    }

    @Test
    void createTaxRate_ShouldReturnCreated() throws Exception {
        // 1. Thay vì dùng 'new', ta Mock đối tượng TaxRateVm để tránh lỗi Constructor không tồn tại
        TaxRateVm taxRateVm = mock(TaxRateVm.class);
        
        // Giả lập các giá trị trả về nếu Controller có sử dụng các Getter của đối tượng này
        // Ví dụ: when(taxRateVm.getId()).thenReturn(1L);

        // 2. Thiết lập Service trả về đối tượng Mock này
        when(taxRateService.createTaxRate(any(TaxRatePostVm.class))).thenReturn(taxRateVm);

        // 3. Chuẩn bị JSON (Đảm bảo các field này khớp với TaxRatePostVm)
        String json = "{\"name\":\"VAT\",\"rate\":10.0,\"taxClassId\":1}";

        // 4. Thực thi Request
        mockMvc.perform(post("/backoffice/tax-rates")
                        // SỬA LỖI CÚ PHÁP: MediaType.APPLICATION_JSON thay vì dòng bị lỗi cũ
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated());
    }

    @Test
    void updateTaxRate_ShouldReturnNoContent() throws Exception {
        // Phủ: updateTaxRate(Long, TaxRatePostVm)
        String json = "{\"name\":\"VAT Update\",\"rate\":12.0}";

        mockMvc.perform(put("/backoffice/tax-rates/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteTaxRate_ShouldReturnNoContent() throws Exception {
        // Phủ: deleteTaxRate(Long)
        mockMvc.perform(delete("/backoffice/tax-rates/{id}", 1L))
                .andExpect(status().isNoContent());
    }
}