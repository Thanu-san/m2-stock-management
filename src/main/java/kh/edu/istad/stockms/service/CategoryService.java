package kh.edu.istad.stockms.service;

import kh.edu.istad.stockms.dto.CategoryIconUpdateRequest;
import kh.edu.istad.stockms.dto.CategoryResponse;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface CategoryService {

    void updateCategoryIcon(Integer id, CategoryIconUpdateRequest categoryIconUpdateRequest);

    List<CategoryResponse> filterCategories(String name, Sort.Direction direction, String sortBy);
}
