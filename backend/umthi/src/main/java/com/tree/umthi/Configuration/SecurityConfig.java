package com.tree.umthi.Configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.tree.umthi.Repository.UserInterface;
import com.tree.umthi.Service.LoginService;

@Configuration
@EnableWebSecurity
public class SecurityConfig{
    @Autowired
    public UserInterface user;
    @Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			.authorizeHttpRequests(auth -> auth
				.requestMatchers("/login","/register/**").permitAll()
				.anyRequest().authenticated()
                
			)
			.csrf(csrf->csrf.ignoringRequestMatchers("/login","/register/**"));
		
		return http.build();
	}

    @Bean
	public BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder(5);
	}

    @Bean
	public AuthenticationManager authManager(){
		DaoAuthenticationProvider auth_provider = new DaoAuthenticationProvider(new LoginService(user));
		auth_provider.setPasswordEncoder(bCryptPasswordEncoder());
		return auth_provider::authenticate;
	}
}
