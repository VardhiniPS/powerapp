package com.power.powerreading.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

import com.power.powerreading.jwt.JwtAuthenticationFilter;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class SecurityConfig {
	@Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
	
	private final JwtAuthenticationFilter jwtFilter;
	
    private final CorsConfigurationSource corsConfigurationSource;

	public SecurityConfig(JwtAuthenticationFilter jwtFilter,CorsConfigurationSource corsConfigurationSource) {
		this.jwtFilter = jwtFilter;
		this.corsConfigurationSource = corsConfigurationSource;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception {
		http.csrf(csrf -> csrf.disable())
				.cors(cors -> cors.configurationSource(corsConfigurationSource))
			.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.authorizeHttpRequests(auth -> auth
					.requestMatchers("/api/auth/**")
			        .permitAll()
			        
			        .requestMatchers("/swagger-ui/**","/v3/api-docs/**","/swagger-resources/**","/webjars/**")
			        .permitAll()

			        .requestMatchers("/api/admin/**")
			        .hasRole("ADMIN")

			        .requestMatchers("/api/users/**")
			        .hasAnyRole("USER","ADMIN")
			        
			        .requestMatchers("/api/users/**","/api/readings/**",
			        		"/api/bills/**","/api/payments/**")
			        .authenticated()
			        
			        .requestMatchers("/api/dashboard/admin")
			        .hasRole("ADMIN")


			        .requestMatchers("/api/dashboard/user")
			        .authenticated()
			        			     
			        .requestMatchers("/api/reports/**")
			        .authenticated()
			        
			        .anyRequest()
			        //.authenticated()
			        .permitAll()
			)
			.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
}