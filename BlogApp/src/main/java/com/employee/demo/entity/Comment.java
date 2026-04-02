package com.employee.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Comment {
	@Id
	@GeneratedValue
	private Long id;
	
	private String content;
	private LocalDateTime createAt;
	
	@ManyToOne
	private User user;
	
	@ManyToOne
	private Post post;

}
