package kh.edu.istad.stockms.service.impl;

import kh.edu.istad.stockms.dto.ProductResponse;
import kh.edu.istad.stockms.mapper.ProductMapper;
import kh.edu.istad.stockms.repository.ProductRepository;
import kh.edu.istad.stockms.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductResponse> findAvailableProduct(Boolean isAvailable, Integer quantity) {
        return productRepository.findAvailableProduct(isAvailable, quantity)
                .stream()
                .map(productMapper::mapProductToProductResponse)
                .toList();
    }
}
