package com.xworkz.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import org.springframework.web.multipart.MultipartFile;



public class StudentDto {
	@Override
	public String toString() {
		return "StudentDto{" +
				"id=" + id +
				", name='" + name + '\'' +
				", email='" + email + '\'' +
				", multipartFile=" + multipartFile +
				'}';
	}

	private int id;
	
	@NotBlank(message = "Student name is required")
	@Size(min = 2, max = 50, message = "Student name must be between 2 and 50 characters")
	private String name;
	
	@NotBlank(message = "Student email is required")
	@Size(min = 2, max = 50, message = "Student email must be between 2 and 50 characters")
	private String email;
	
	
	
	private MultipartFile multipartFile;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	

	public MultipartFile getMultipartFile() {
		return multipartFile;
	}

	public void setMultipartFile(MultipartFile multipartFile) {
		this.multipartFile = multipartFile;
	}
	
	
	

}
