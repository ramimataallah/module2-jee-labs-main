package com.module2.basic.service;

import com.module2.basic.dto.ProductRequestDto;
import com.module2.basic.dto.ProductResponseDto;

import java.util.List;

public interface ProductService {

    ProductResponseDto create(ProductRequestDto requestDto);

    ProductResponseDto getById(Long id);

    List<ProductResponseDto> getAll();

    ProductResponseDto update(Long id, ProductRequestDto requestDto);

    void delete(Long id);
}
