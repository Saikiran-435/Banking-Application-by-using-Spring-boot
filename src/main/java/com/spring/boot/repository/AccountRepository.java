package com.spring.boot.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.spring.boot.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{

}
