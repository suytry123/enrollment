package com.university.enrollment.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.university.enrollment.service.StudentService;

@Service
public class UserDetailsServiceImpl implements UserDetailsService{

	@Autowired
	private StudentService studentService;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return studentService.findUserByUsername(username)
			.orElseThrow(() -> new UsernameNotFoundException("Student not found"));
	}

}
