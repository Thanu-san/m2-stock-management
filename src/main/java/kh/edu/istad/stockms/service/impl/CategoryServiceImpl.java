package kh.edu.istad.stockms.service.impl;

import kh.edu.istad.stockms.dto.CategoryIconUpdateRequest;
import kh.edu.istad.stockms.dto.CategoryResponse;
import kh.edu.istad.stockms.mapper.CategoryMapper;
import kh.edu.istad.stockms.repository.CategoryRepository;
import kh.edu.istad.stockms.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public void updateCategoryIcon(Integer id, CategoryIconUpdateRequest categoryIconUpdateRequest) {
        if (!categoryRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category Not Found");
        }
        categoryRepository.updateCategoryIcon(id, categoryIconUpdateRequest.icon());
    }

    @Override
    public List<CategoryResponse> filterCategories(String name, Sort.Direction direction, String sortBy) {
        Sort sort = Sort.by(direction, sortBy);
        return categoryRepository.filterCategories(name, sort)
                .stream()
                .map(categoryMapper::mapCategoryToCategoryResponse)
                .toList();
    }
}
