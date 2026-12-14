
package com.example.demo.Controllers;

import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController 
{

	
	@Autowired
	UserService us;
	
	
    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody User data) {

    		data.setId(UUID.randomUUID().toString());
    		us.register(data);
        
        return ResponseEntity.ok(
            Map.of("message", "Data received successfully")
        );
    }
    
    
    @PostMapping("/login")
    public ResponseEntity<?>login(@RequestBody User data)
    {
    		if(us.existUser(data.getEmail(), data.getPassword()))
    		{
    			return ResponseEntity.ok(
    	                Map.of("message", "Login successfully")
    	            );
    		}
    	     
    	    
    	    return ResponseEntity.status(401).body(
    	            Map.of("message", "Invalid Email or Password")
    	        );
    }
}
