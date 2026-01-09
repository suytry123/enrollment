package com.university.enrollment.security;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.university.enrollment.config.AppProperties;
import com.university.enrollment.entity.Student;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class JwtUtils {

	private final AppProperties appProperties;

	public JwtUtils(AppProperties appProperties) {
		this.appProperties = appProperties;
	}

	private String jwtSecret() {
		return appProperties.getJwtSecret();
	}

	private int jwtExpirationMs() {
		return appProperties.getJwtExpirationMs();
	}

	public String generateJwtToken(String username) {
		return Jwts.builder().setSubject(username).setIssuedAt(new Date())
				.setExpiration(new Date((new Date()).getTime() + jwtExpirationMs()))
				.signWith(key(), SignatureAlgorithm.HS256).compact();
	}

	public String generateJwtToken(String username, List<String> authorities) {
		Date now = new Date();
		return Jwts.builder().setSubject(username)
				.claim("authorities",
						authorities.stream().map(role -> Map.of("authority", role)).collect(Collectors.toList()))
				.setIssuedAt(now).setExpiration(new Date(now.getTime() + jwtExpirationMs()))
				.signWith(key(), SignatureAlgorithm.HS256).compact();
	}

	/*
	 * public String generateJwtToken(AuthUser userPrincipal) { return
	 * Jwts.builder() .setSubject(userPrincipal.getUsername()) .claim("authorities",
	 * userPrincipal.getAuthorities() .stream() .map(GrantedAuthority::getAuthority)
	 * .collect(Collectors.toList())) .setIssuedAt(new Date()) .setExpiration(new
	 * Date((new Date()).getTime() + jwtExpirationMs))
	 * .signWith(SignatureAlgorithm.HS512, jwtSecret) .compact(); }
	 */

	public String generateToken(Student student, String action) {
		// Set the subject as the user's email and include the action (approve or
		// reject)
		return Jwts.builder().setSubject(student.getEmail()) // Subject is the user's email
				.claim("action", action) // The action (approve or reject)
				.setIssuedAt(new Date()) // Set the issue date
				.setExpiration(new Date(System.currentTimeMillis() + 86400000)) // Token expires in 24 hours
				.signWith(key(), SignatureAlgorithm.HS256).compact(); // Create the token
	}

//    public Claims getClaimsFromToken(String token) {
//        return Jwts.parser().setSigningKey(key()).parseClaimsJws(token).getBody();
//    }

	public Claims getClaimsFromToken(String token) {
		return Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token).getBody();
	}

//public String generateJwtToken(User user) {
//return generateJwtToken(user.getUsername());
//}

	/*
	 * private Key key() { try { // Try to decode as Base64 first return
	 * Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret)); } catch
	 * (IllegalArgumentException e) { // If Base64 decoding fails, use the raw
	 * string return
	 * Keys.hmacShaKeyFor(jwtSecret.getBytes(java.nio.charset.StandardCharsets.UTF_8
	 * )); } }
	 */
	

	private Key key() {
	    String secret = appProperties.getJwtSecret();
	    if (secret == null || secret.isBlank()) {
	        throw new IllegalStateException(
	            "JWT secret is not configured. Set 'app.jwtSecret' property or environment variable APP_JWTSECRET."
	        );
	    }

	    byte[] keyBytes;
	    try {
	        keyBytes = Decoders.BASE64.decode(secret);
	    } catch (IllegalArgumentException e) {
	        keyBytes = secret.getBytes(StandardCharsets.UTF_8);
	    }

	    if (keyBytes.length < 32) {
	        throw new IllegalStateException(
	            "JWT secret is too short for HS256. Must be at least 32 bytes."
	        );
	    }

	    return Keys.hmacShaKeyFor(keyBytes);
	}

//	private Key key() {
//		String secret = jwtSecret();
//		if (secret == null || secret.isBlank()) {
//			throw new IllegalStateException(
//					"JWT secret is not configured. Set 'app.jwtSecret' property or an environment variable APP_JWTSECRET.");
//		}
//		byte[] keyBytes;
//		try {
//			keyBytes = Decoders.BASE64.decode(secret);
//		} catch (IllegalArgumentException e) {
//			keyBytes = secret.getBytes(StandardCharsets.UTF_8);
//		}
//		if (keyBytes.length < 32) { // HS256 requires 256-bit key (32 bytes)
//			throw new IllegalStateException(
//					"JWT secret is too short for HS256. Provide a 256-bit (32-byte) key or Base64-encoded equivalent via 'app.jwtSecret'.");
//		}
//		return Keys.hmacShaKeyFor(keyBytes);
//	}

//	private Key key() {
//		return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret()));
//		// return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
//	}

	public String getUserNameFromJwtToken(String token) {
		return Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token).getBody().getSubject();
	}

	public boolean validateJwtToken(String authToken) {
		try {
			Jwts.parserBuilder().setSigningKey(key()).build().parse(authToken);
			return true;
		} catch (MalformedJwtException e) {
			log.error("Invalid JWT token: {}", e.getMessage());
		} catch (ExpiredJwtException e) {
			log.error("JWT token is expired: {}", e.getMessage());
		} catch (UnsupportedJwtException e) {
			log.error("JWT token is unsupported: {}", e.getMessage());
		} catch (IllegalArgumentException e) {
			log.error("JWT claims string is empty: {}", e.getMessage());
		}

		return false;
	}
}
