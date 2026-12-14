package com.example.demo.service;

import com.example.demo.entity.User;

public interface UserService 
{
	public void register(User u1);
	
	public boolean existUser(String email,String password);
}
