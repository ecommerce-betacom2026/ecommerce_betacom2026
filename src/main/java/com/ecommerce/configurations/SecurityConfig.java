package com.ecommerce.configurations;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	@Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtAuthenticationConverter jwtAuthenticationConverter,
            @Qualifier("jwtDecoder") JwtDecoder jwtDecoder) throws Exception {

        return http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            )
            .authorizeHttpRequests(auth -> auth              //da cambiare
                .requestMatchers("/rest/user/public/**").permitAll()
                .requestMatchers("/rest/user/admin/**").hasRole("ADMIN")
                .requestMatchers("/rest/user/user/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/rest/cart/admin/**").hasRole("ADMIN")
                .requestMatchers("/rest/cart/user/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/rest/category/admin/**").hasRole("ADMIN")
                .requestMatchers("/rest/category/user/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/rest/order/admin/**").hasRole("ADMIN")
                .requestMatchers("/rest/order/user/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/rest/product/admin/**").hasRole("ADMIN")
                .requestMatchers("/rest/product/user/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/rest/rating/user/**").hasAnyRole("USER", "ADMIN")
                .requestMatchers("/rest/rating/admin/**").hasRole("ADMIN")
                .requestMatchers("/swagger-ui/**","/swagger-ui.html","/v3/api-docs/**", "/rest/category/public/**").permitAll()
                .anyRequest() .authenticated()

            )
            .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> jwt
                    .decoder(jwtDecoder)
                    .jwtAuthenticationConverter(jwtAuthenticationConverter)
            ))
            .build(); 
    }
	
	
	 @Bean
	 JwtAuthenticationConverter jwtAuthenticationConverter() {

	        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
	        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
	            String role = jwt.getClaimAsString("role");
	            if (role == null || role.isBlank()) {
	                return List.of();
	            }
	            return List.of(new SimpleGrantedAuthority("ROLE_" + role));
	        });
	        return converter;
	    }
	 
	 @Bean
	 AuthenticationManager authenticationManager(
	            AuthenticationConfiguration configuration)
	            throws Exception {

	        return configuration.getAuthenticationManager();
	    }
	    
	    @Bean
	    PasswordEncoder passwordEncoder() { 
	        return new BCryptPasswordEncoder();
	    }
	
}
