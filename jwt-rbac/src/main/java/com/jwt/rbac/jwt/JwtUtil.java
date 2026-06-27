package com.jwt.rbac.jwt;

import com.jwt.rbac.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

	@Value("${jwt.secret}")
	private String secret;

	@Value("${jwt.expiration}")
	private long expiration;

	private Key key;

	@PostConstruct
	public void init() {
		this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}

	public String generateToken(User user) {

		Map<String, Object> claims = new HashMap<>();

		claims.put("userId", user.getId());
		claims.put("name", user.getName());
		claims.put("role", user.getRole().name());

		return Jwts.builder().claims(claims).subject(user.getEmail()).issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + expiration)).signWith(key).compact();
	}

	public String extractUsername(String token) {

		return extractClaims(token).getSubject();
	}

	public boolean isTokenValid(String token, String email) {

		return extractUsername(token).equals(email) && !extractClaims(token).getExpiration().before(new Date());
	}

	private Claims extractClaims(String token) {

		return Jwts.parser().verifyWith((javax.crypto.SecretKey) key).build().parseSignedClaims(token).getPayload();
	}

}