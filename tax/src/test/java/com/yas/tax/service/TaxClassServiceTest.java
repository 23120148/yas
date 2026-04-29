package com.yas.tax.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.yas.tax.model.TaxClass;
import com.yas.tax.repository.TaxClassRepository;
import com.yas.tax.viewmodel.taxclass.TaxClassVm;
import com.yas.tax.viewmodel.taxclass.TaxClassPostVm;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class TaxClassServiceTest {

    @Mock
    private TaxClassRepository taxClassRepository;

    @InjectMocks
    private TaxClassService taxClassService;

    @Test
    void findAllTaxClasses_ShouldReturnList() {
        TaxClass taxClass = new TaxClass();
        taxClass.setName("Standard");
        
        // SỬA TẠI ĐÂY: Thêm any(org.springframework.data.domain.Sort.class) 
        // để khớp với code thực tế gọi findAll(Sort.by(...))
        when(taxClassRepository.findAll(any(org.springframework.data.domain.Sort.class)))
            .thenReturn(List.of(taxClass));

        List<TaxClassVm> result = taxClassService.findAllTaxClasses();

        assertThat(result).isNotEmpty();
    }

    @Test
    void findById_ShouldReturnTaxClass() {
        // Phủ phương thức: findById(Long)
        TaxClass taxClass = new TaxClass();
        taxClass.setId(1L);
        when(taxClassRepository.findById(1L)).thenReturn(Optional.of(taxClass));

        TaxClassVm result = taxClassService.findById(1L);

        assertThat(result).isNotNull();
    }

    @Test
    void delete_ShouldCallRepository() {
        // Chuẩn bị dữ liệu mẫu
        TaxClass taxClass = new TaxClass();
        taxClass.setId(1L);
        
        // GIẢI PHÁP: Mock existsById trả về true vì service dùng existsById() không phải findById()
        when(taxClassRepository.existsById(1L)).thenReturn(true);
        
        // Thực thi
        taxClassService.delete(1L);

        // Kiểm chứng
        verify(taxClassRepository).deleteById(1L);
    }

    @Test
    void testTaxClassPostVm_Coverage() {
        // Tráo đổi vị trí: "Value Added Tax" lên trước, "VAT" ra sau
        // (Hoặc kiểm tra lại Constructor của TaxClassPostVm để truyền cho đúng)
        TaxClassPostVm postVm = new TaxClassPostVm("Value Added Tax", "VAT");
        
        var model = postVm.toModel();
        
        assertThat(model).isNotNull();
        // Bây giờ model.getName() sẽ trả về "VAT" đúng như mong đợi
        assertThat(model.getName()).isEqualTo("VAT");
    }
}