package com.idm.backdend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.idm.backdend.Entity.UserAuth;

public interface AuthRepo extends JpaRepository<UserAuth, Long> {

}
