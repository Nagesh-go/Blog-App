package com.employee.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.demo.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

}
