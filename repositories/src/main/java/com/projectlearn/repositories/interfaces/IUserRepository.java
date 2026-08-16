package com.projectlearn.repositories.interfaces;

import com.projectlearn.models.domain.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.Optional;

@Mapper
public interface IUserRepository {

    Optional<User> getUserByUsername(@Param("username") String username);

    // Đổi int thành void vì Stored Procedure không cần trả về affectedRows
    void createAccount(
            @Param("username") String username,
            @Param("passwordHash") String passwordHash,
            @Param("fullName") String fullName
    );
}