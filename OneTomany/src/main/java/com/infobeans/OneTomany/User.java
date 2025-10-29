package com.infobeans.OneTomany;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class User {

	@Id
	   private int userId;
	   private String firstName;
	   private String address;
	   
	   @OneToMany(cascade = CascadeType.ALL,mappedBy = "user")
	   private List<Post> posts=new ArrayList<Post>();

	public User(int userId, String firstName, String address, List<Post> posts) {
		super();
		this.userId = userId;
		this.firstName = firstName;
		this.address = address;
		this.posts = posts;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<Post> getPosts() {
		return posts;
	}

	public void setPosts(List<Post> posts) {
		this.posts = posts;
	}

	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "User [userId=" + userId + ", firstName=" + firstName + ", address=" + address + ", posts=" + posts
				+ "]";
	}
	   
	   
	   
	   
	   
	   
}
