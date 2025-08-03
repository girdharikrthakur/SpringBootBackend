package com.idm.backdend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.idm.backdend.Entity.Comments;

public interface CommentRepo extends JpaRepository<Comments,Long>
 {

}
