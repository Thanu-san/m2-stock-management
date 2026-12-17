package kh.edu.istad.stockms.service;

import kh.edu.istad.stockms.dto.CreateUserRequest;
import kh.edu.istad.stockms.dto.UserResponse;
import kh.edu.istad.stockms.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    UserResponse create(CreateUserRequest createUserRequest);

    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);

    void deleteById(UUID id);
}
