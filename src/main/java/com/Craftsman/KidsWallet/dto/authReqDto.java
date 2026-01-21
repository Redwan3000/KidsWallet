package com.Craftsman.KidsWallet.dto;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class authReqDto {

    private String email;
    private String password;
    private String role;
    private String name;

}
