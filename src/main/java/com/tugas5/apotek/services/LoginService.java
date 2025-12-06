package com.tugas5.apotek.services;

import com.tugas5.apotek.models.Login;
import com.tugas5.apotek.repositories.LoginRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LoginService {
    
    @Autowired
    private LoginRepository loginRepository;

    public void registerUser(Login login) {
        loginRepository.save(login);
    }

    public boolean loginUser(String username, String password) {
        List<Login> user = loginRepository.findByUsernameAndPassword(username, password);
        return !user.isEmpty();
    }
}