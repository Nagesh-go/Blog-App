package com.employee.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.demo.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long> {

}
