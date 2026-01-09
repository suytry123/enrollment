package com.university.enrollment.jwt;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.university.enrollment.exception.ApiException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TokenVerifyFIlter extends OncePerRequestFilter {

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String path = request.getServletPath();

		// 🔥 DO NOT verify token for login/signup
		if (path.startsWith("/api/auth")) {
			filterChain.doFilter(request, response);
			return;
		}

		String authorizationHeader = request.getHeader("Authorization");

		if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}

		String token = authorizationHeader.replace("Bearer ", "");
		String secretKey = "sddfasfsdfsfsfdddddddddddddddddsddfasfsdfsfsfddddddddddddddddd";

		try {
			Jws<Claims> claimsJws = Jwts.parserBuilder().setSigningKey(Keys.hmacShaKeyFor(secretKey.getBytes())).build()
					.parseClaimsJws(token);

			Claims body = claimsJws.getBody();
			String username = body.getSubject();

			List<Map<String, String>> authorities = (List<Map<String, String>>) body.get("authorities");

			Set<SimpleGrantedAuthority> grantedAuthorities = authorities.stream()
					.map(a -> new SimpleGrantedAuthority(a.get("authority"))).collect(Collectors.toSet());

			Authentication authentication = new UsernamePasswordAuthenticationToken(username, null, grantedAuthorities);

			SecurityContextHolder.getContext().setAuthentication(authentication);

			filterChain.doFilter(request, response);

		} catch (JwtException e) {
			throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid or expired token");
		}
	}

//	@Override
//	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
//			throws ServletException, IOException {
//		String authorizationHeader = request.getHeader("Authorization");
//		if(Objects.isNull(authorizationHeader) || !authorizationHeader.startsWith("Bearer ")) {
//			filterChain.doFilter(request, response);
//			return;
//		}
//		
//		String token = authorizationHeader.replace("Bearer ", "");
//		String secretKey = "sddfasfsdfsfsfdddddddddddddddddsddfasfsdfsfsfddddddddddddddddd";
//		try {
//			 Jws<Claims> claimsJws = Jwts.parserBuilder()
//					 .setSigningKey(Keys.hmacShaKeyFor(secretKey.getBytes()))
//					 .build()
//					 .parseClaimsJws(token);
//			 Claims body = claimsJws.getBody();
//			 String username = body.getSubject();
//			 List<Map<String, String>> authorities = (List<Map<String, String>>) body.get("authorities");
//					 
//			 Set<SimpleGrantedAuthority> grantedAuthorities = authorities.stream()
//					 .map(x -> new SimpleGrantedAuthority(x.get("authority")))
//					 .collect(Collectors.toSet());
//					 
//			Authentication authentication = new UsernamePasswordAuthenticationToken(username, null, grantedAuthorities);
//			SecurityContextHolder.getContext().setAuthentication(authentication);
//			filterChain.doFilter(request, response);
//		}catch (ExpiredJwtException e) {
//			log.info(e.getMessage());
//			e.printStackTrace();
//			throw new ApiException(HttpStatus.BAD_REQUEST, e.getMessage());
//		}
//		catch (SignatureException e) {
//	        log.error("JWT Signature Verification Failed: " + e.getMessage());
//	        throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid token signature");
//	    } catch (JwtException e) {
//	        log.error("JWT Processing Error: " + e.getMessage());
//	        throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid token");
//	    }
//	}
}
