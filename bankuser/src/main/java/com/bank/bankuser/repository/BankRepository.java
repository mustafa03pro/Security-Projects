package com.bank.bankuser.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.bankuser.model.BankAccount;
import com.bank.bankuser.model.AppUser;

public interface BankRepository extends JpaRepository<BankAccount, Long>{
    List<BankAccount> findByUser(AppUser user);
}
