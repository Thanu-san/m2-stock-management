package kh.edu.istad.stockms.service;

import kh.edu.istad.stockms.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    List<ProductResponse> findAvailableProduct(Boolean isAvailable, Integer quantity);
}
