package com.Craftsman.KidsWallet.service;

import com.Craftsman.KidsWallet.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class authService {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User login(String email, String password) {
        User user= userService.findUserByEmail(email);
        if(user !=null && passwordEncoder.matches(password,user.getPassword())){
            return user;
        }
        return null;
    }
}
