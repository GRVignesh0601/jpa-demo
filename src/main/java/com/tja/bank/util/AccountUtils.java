package com.tja.bank.util;

import lombok.Getter;
import lombok.Setter;

import java.time.Year;

@Setter
@Getter
public class AccountUtils {

    public static final String ACCOUNT_EXISTS_CODE = "001";
    public static final String ACCOUNT_SUCESSFULL_CODE = "002";
    public static final String ACCOUNT_EXISTS_MESSAGE = "Account/User is already exists";
    public static final String ACCOUNT_SUCESSFULL_MESSAGE = "Account/User is successfully created";

    public static String generateRandomNumber() {
        Year currentYear = Year.now();
        int min = 100000;
        int max = 999999;
        int randmNumber = (int) Math.floor(Math.random() * (max - min + 1));
        String randomNumber = String.valueOf(randmNumber);
        String year = String.valueOf(currentYear);
        return year + randomNumber;

    }
}

