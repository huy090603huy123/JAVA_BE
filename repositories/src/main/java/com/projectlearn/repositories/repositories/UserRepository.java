/*
package com.projectlearn.repositories.repositories;

import com.projectlearn.models.domain.User;
import com.projectlearn.repositories.interfaces.IUserRepository;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository implements IUserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Optional<User> getUserByUsername(String username) {
        // Dùng cú pháp chuẩn {call ...} của JDBC, tuyệt đối không bị lỗi nhầm thành Function
        String sql = "{call SPA_User_GetUserByUsername(?)}";

        try {
            // Tương đương Dapper: Gọi store và tự động map dữ liệu trả về vào class User
            List<User> users = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(User.class), username);

            if (users != null && !users.isEmpty()) {
                return Optional.of(users.get(0));
            }
            return Optional.empty();
        } catch (Exception e) {
            // In chi tiết lỗi ra màn hình Console để kiểm soát
            e.printStackTrace();
            return Optional.empty();
        }
    }


    @Override
    public boolean createAccount(String username, String passwordHash, String fullName) {
        // Dùng cú pháp chuẩn gọi Store Procedure
        String sql = "{call SPA_User_CreateAccount(?, ?, ?)}";
        try {
            // Dùng jdbcTemplate.update để thực thi các lệnh INSERT/UPDATE/DELETE
            jdbcTemplate.update(sql, username, passwordHash, fullName);
            return true; // Nếu không có lỗi văng ra nghĩa là thành công
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

*/
