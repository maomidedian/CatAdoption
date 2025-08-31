package com.feiqi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;

@Entity
@Table(name = "cat")
public class Cat {

	public Cat() {
	};

	public Cat(String catname, String place, String age, String catimage, String catmessage, String contact) {
		this.catname = catname;
		this.place = place;
		this.age = age;
		this.catimage = catimage;
		this.catmessage = catmessage;
		this.contact = contact;
	};

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotBlank(message = "给猫猫取个名字吧(つ´ω`)つ")
	private String catname;
	@NotBlank(message = "猫猫现在在哪呢(つ´ω`)つ")
	private String place;
	@Column(name = "age")
	private String age;
	@NotBlank(message = "请上传猫猫美照，可以更快找到主人哦(つ´ω`)つ")
	@Column(name = "catimage", columnDefinition = "TEXT")
	private String catimage = "../images/cat/";
	@Column(name = "catmessage", columnDefinition = "TEXT")
	private String catmessage;
	@NotBlank(message = "联系方式很重要！")
	private String contact;

	private String username;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCatname() {
		return catname;
	}

	public void setCatname(String catname) {
		this.catname = catname;
	}

	public String getPlace() {
		return place;
	}

	public void setPlace(String place) {
		this.place = place;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		if (age == null || age.isEmpty()) {
			age = "不知";
		}
		this.age = age;
	}

	public String getCatimage() {
		return catimage;
	}

	public void setCatimage(String catimage) {
		this.catimage = catimage;
	}

	public String getCatmessage() {
		return catmessage;
	}

	public void setCatmessage(String catmessage) {
		if (catmessage == null || catmessage.isEmpty()) {
			catmessage = "主人很懒，什么都没有写/ᐠ｡ꞈ｡ᐟ\\";
		}
		this.catmessage = catmessage;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

}