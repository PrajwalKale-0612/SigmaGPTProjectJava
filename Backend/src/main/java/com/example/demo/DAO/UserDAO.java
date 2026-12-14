package com.example.demo.DAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepo;
import com.example.demo.service.UserService;

@Service
public class UserDAO implements UserService 
{
	@Autowired
	UserRepo ur;
	
	@Override
	public void register(User u1) 
	{
		if(ur.existsByEmail(u1.getEmail()))
		{
			throw new RuntimeException("Email already registered");
		}
		ur.save(u1);
	}

	@Override
	public boolean existUser(String email, String password) 
	{
		if(ur.existsByEmailAndPassword(email, password))
		{
			return true;
		}
		return false;
	}

}
