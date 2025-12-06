package com.tugas5.apotek.repositories;

import com.tugas5.apotek.models.Login;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LoginRepository extends JpaRepository<Login, Integer> {
    List<Login> findByUsernameAndPassword(String username, String password);
}