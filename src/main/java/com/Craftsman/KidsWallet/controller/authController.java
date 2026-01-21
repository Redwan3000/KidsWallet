package com.Craftsman.KidsWallet.controller;


import com.Craftsman.KidsWallet.entity.User;
import com.Craftsman.KidsWallet.dto.authReqDto;
import com.Craftsman.KidsWallet.service.UserService;
import com.Craftsman.KidsWallet.service.authService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class authController {
    @Autowired
    private UserService userService;

    @Autowired
    private authService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody authReqDto request) {
        User user = userService.registerUser(
                request.getEmail(),
                request.getPassword(),
                request.getName(),
                request.getRole()
        );
        return ResponseEntity.ok(user);
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody authReqDto request) {
        User user = authService.login(request.getEmail(), request.getPassword());

        if (user != null) {
            return ResponseEntity.ok("Login successful for: " + user.getEmail());
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
}
