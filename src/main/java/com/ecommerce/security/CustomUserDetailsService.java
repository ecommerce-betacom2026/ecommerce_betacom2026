package com.ecommerce.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ecommerce.models.User;
import com.ecommerce.repositories.IUserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService{
	
	private final IUserRepository userR;
    /*
     * Quando un utente tenta il login
     *  Spring Security chiama loadUserByUsername().
     */
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User u = userR.findByUserName(username).orElseThrow(() -> new UsernameNotFoundException("user not found"));
		
		return org.springframework.security.core.userdetails.User.builder()
				.username(u.getUserName())
				.password(u.getPassword())
				.roles(u.getRole().name())
				.disabled(!Boolean.TRUE.equals(u.getActive())) // gestisce l'attivazione dell'utente
				.build();
	}
	
}
