package com.MediCare.cloud.config;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class Jwtutil {

	private final String SECRET = "my-secret-key-my-secret-key-my-secret-key-12345";

	private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

	public String generateToken(String username) {
		return Jwts.builder().setSubject(username).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
				.signWith(key, SignatureAlgorithm.HS256).compact();
	}

	public String extractUsername(String token) {

		return Jwts.parser().setSigningKey(Keys.hmacShaKeyFor(SECRET.getBytes())).build().parseClaimsJws(token)
				.getBody().getSubject();
	}

	public boolean validateToken(String token, String username) {

		return extractUsername(token).equals(username);
	}
}
