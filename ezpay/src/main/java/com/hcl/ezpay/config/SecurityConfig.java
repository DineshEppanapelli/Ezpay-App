package com.hcl.ezpay.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
 
        http
            .csrf().disable()   // ✅ disable csrf
            .authorizeHttpRequests()
            .anyRequest().permitAll();  // ✅ allow all
 
        return http.build();
    }
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
 
        http
            .cors().and()           // ✅ enable CORS
            .csrf().disable()      // ✅ disable csrf
 
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/users/register").permitAll()   // ✅ allow register API
                .anyRequest().authenticated()
            )
 
            .httpBasic().disable();   // ✅ disable login popup
 
        return http.build();
    }
}
