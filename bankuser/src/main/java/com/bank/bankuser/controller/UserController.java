package com.bank.bankuser.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.bankuser.model.AppUser;
import com.bank.bankuser.model.BankAccount;
import com.bank.bankuser.repository.BankRepository;
import com.bank.bankuser.repository.UserRepository;

@RestController
@RequestMapping("/api/bank")
public class UserController {
    
    @Autowired private UserRepository userRepository;
    @Autowired private BankRepository bankRepository;

    @GetMapping
    public ResponseEntity<List<BankAccount>> getMyAccount(org.springframework.security.core.Authentication authentication){
        String username = authentication.getName();
        AppUser user = userRepository.findByUsername(username).orElseThrow();
        List<BankAccount> accounts = bankRepository.findByUser(user);
        return ResponseEntity.ok(accounts);
    }
}
