package com.ecommerce.services.implementations;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ecommerce.dtos.input.LoginReq;
import com.ecommerce.dtos.output.LoginDTO;
import com.ecommerce.dtos.output.LoginResult;
import com.ecommerce.exceptions.EcommerceException;
import com.ecommerce.models.User;
import com.ecommerce.repositories.IUserRepository;
import com.ecommerce.security.JwtService;
import com.ecommerce.services.interfaces.IAuthServices;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthImpl implements IAuthServices{
	
	private final AuthenticationManager authManager;
    private final IUserRepository userR;
    private final JwtService jwtService;

	@Override
	public LoginResult login(LoginReq req) throws Exception {
		authManager.authenticate(
	            new UsernamePasswordAuthenticationToken(
	                req.getUserName(),
	                req.getPassword()
	            )
	        );

	        User u = userR
	            .findByUserName(req.getUserName())
	            .orElseThrow(() -> new UsernameNotFoundException("user_ntfnd"));
	        
	        String token = jwtService.generateToken(u);

	        LoginDTO dto = LoginDTO.builder()
	        		.tokenType("access")
	        		.accessToken(token)
	        		.build();
	        
	        String refreshToken = jwtService.generateRefreshToken(u);
	        return new LoginResult(dto, refreshToken);
	}

	@Override
	public LoginDTO refresh(String refreshToken) {
		if (refreshToken == null || refreshToken.isBlank()) {
            throw new EcommerceException("refresh_token_missing");
        }

        // Validazione del refresh token
        String userName = jwtService.validateRefreshToken(refreshToken);

        // Recupero dell'utente
        User u = userR
                .findByUserName(userName)
                .orElseThrow(() -> new EcommerceException("user_ntfnd"));
        
        // Controllo se l'utente è attivo
		if (!Boolean.TRUE.equals(u.getActive())) {
		    throw new EcommerceException("user_disabled");
		}

        // Generazione del nuovo access token
        String token = jwtService.generateToken(u);

        return LoginDTO.builder()
        		.tokenType("access")
                .accessToken(token)
                .build();
	}

}
