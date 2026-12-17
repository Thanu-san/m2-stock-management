package kh.edu.istad.stockms.controller;

import kh.edu.istad.stockms.dto.ProductResponse;
import kh.edu.istad.stockms.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/available")
    public List<ProductResponse> findAvailableProduct(
            @RequestParam(required = false, defaultValue = "true") Boolean isAvailable,
            @RequestParam(required = false, defaultValue = "0") Integer quantity
    ) {
        return productService.findAvailableProduct(isAvailable, quantity);
    }
}
