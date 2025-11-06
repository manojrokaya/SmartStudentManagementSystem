package com.stu.model;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;


	@Column(unique = true, nullable = false)
	private String username;


	@Column(nullable = false)
	private String password; // stored as BCrypt hash


	@Enumerated(EnumType.STRING)
	private Role role;
}
