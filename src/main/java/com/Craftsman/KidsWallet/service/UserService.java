package com.Craftsman.KidsWallet.service;

import com.Craftsman.KidsWallet.entity.User;
import com.Craftsman.KidsWallet.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

public User registerUser( String email, String password ,String name, String role) {
    User user = new User();
    user.setEmail(email);
    user.setPassword(passwordEncoder.encode(password));
    user.setName(name);
    user.setRole(role.toUpperCase());

    return userRepo.save(user);

}

public User findUserByEmail(String email) {
    return userRepo.findByEmail(email).orElse(null);
}


}
