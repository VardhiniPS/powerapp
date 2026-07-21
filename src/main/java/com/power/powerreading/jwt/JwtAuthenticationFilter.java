package com.power.powerreading.jwt;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.power.powerreading.security.CustomUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private final JwtUtil jwtUtil;

	private final CustomUserDetailsService userDetailsService;

	private static final Logger log = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

	public JwtAuthenticationFilter(JwtUtil jwtUtil, CustomUserDetailsService userDetailsService) {

		this.jwtUtil = jwtUtil;

		this.userDetailsService = userDetailsService;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String requestURI = request.getRequestURI();

		log.info("Incoming request: {} {}", request.getMethod(), requestURI);

		String header = request.getHeader("Authorization");

		String token = null;

		String email = null;

		try {

			if (header != null && header.startsWith("Bearer ")) {

				token = header.substring(7);

				log.debug("JWT token received");

				email = jwtUtil.extractEmail(token);

				log.debug("JWT user email: {}", email);

			} else {

				log.debug("No JWT token found in request");

			}

			if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {

				UserDetails userDetails = userDetailsService.loadUserByUsername(email);

				if (jwtUtil.validateToken(token)) {

					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,
							null, userDetails.getAuthorities());

					authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

					SecurityContextHolder.getContext().setAuthentication(authToken);

					log.info("JWT authentication successful for user: {}", email);

				}

				else {

					log.warn("Invalid JWT token for user: {}", email);

				}

			}

		} catch (Exception e) {

			log.error("JWT authentication failed: {}", e.getMessage());

		}

		filterChain.doFilter(request, response);

	}

}