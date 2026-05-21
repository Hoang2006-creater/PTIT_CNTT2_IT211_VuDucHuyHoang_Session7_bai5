package com.re.session7_bai5.service;



import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public String performTransaction(String toWallet, double amount) {
        return "Giao dịch thành công tới ví " + toWallet + " với số tiền " + amount + " USD";
    }
}
