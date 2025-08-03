package com.idm.backdend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.idm.backdend.Entity.Post;

public interface PostRepo extends JpaRepository<Post, Long> {

}
