package com.feiqi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "master")
public class Master {
	public Master() {
	};

	public Master(String username, String userpwd) {
		this.username = username;
		this.userpwd = userpwd;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "用户名不能为空")
	private String username;

	@NotBlank(message = "密码不能为空")
	private String userpwd;

	private String avatar = "../images/user_ico.png";

	@NotBlank(message = "邮箱不能为空")
	@Email(message = "邮箱格式不正确")
	/* @jakarta.validation.constraints.Email(message = "邮箱格式不正确") */
	private String email;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getUserpwd() {
		return userpwd;
	}

	public void setUserpwd(String userpwd) {
		this.userpwd = userpwd;
	}

	public String getAvatar() {
		return avatar;
	}

	public void setAvatar(String avatar) {
		if (avatar == null || avatar.trim().isEmpty()) {
			this.avatar = "../images/user_ico.png";
		} else {
			this.avatar = avatar;
		}
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}