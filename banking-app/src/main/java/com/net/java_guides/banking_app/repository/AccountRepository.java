package com.net.java_guides.banking_app.repository;

import com.net.java_guides.banking_app.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
}
