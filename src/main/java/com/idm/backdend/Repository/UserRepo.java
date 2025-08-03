package com.idm.backdend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.idm.backdend.Entity.User;

public interface UserRepo extends JpaRepository<User, Long> {

}