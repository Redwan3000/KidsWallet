package com.Craftsman.KidsWallet.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class spendingLimitDto {

private Long childId;
    private String category;
    private Double weeklyLimit;
    private  String resetsOn;

}
