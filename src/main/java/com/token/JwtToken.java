package com.token;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtParserBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.*;

@Component
public class JwtToken {
	
	@Value("${jwt.token.validity}")
	private long JWT_VALIDITY;
	
	@Value("${jwt.secret}")
	private String SECRET_KEY;
	
	public String generateMyToken(UserDetails userDetails) {
		
		List<String> roles=new ArrayList<>(); //LIST OF ROLES
		
		for(GrantedAuthority grantedAuthority   : userDetails.getAuthorities() ) {
			roles.add(grantedAuthority.getAuthority());
		}
		
		Map<String, Object> claims = new HashMap<>();
		claims.put("roles", roles);
		
		 String token = Jwts.builder()
		.claims(claims)
		.subject(userDetails.getUsername())//USERNAME
		.issuedAt(new Date(System.currentTimeMillis()))  
		.expiration(new Date(System.currentTimeMillis()+ JWT_VALIDITY*1000))
		.signWith( getKey(), Jwts.SIG.HS512)
		.compact();
		
		return token;
	}
	
	private SecretKey getKey() {
		byte[] bytes = SECRET_KEY.getBytes();
		SecretKey key = Keys.hmacShaKeyFor(bytes);
		return key;
	}
	
	
	//==========================================================================
	
	
	private Jws<Claims> getAllClaimsFromToken(String token) {
		
		JwtParserBuilder parser = Jwts.parser();
		Jws<Claims> claims = parser.verifyWith(getKey()).build().parseSignedClaims(token);
		return claims;
		
	}
	
	public String getUsernameFromToken(String token) {
		return getAllClaimsFromToken(token).getPayload().getSubject();
	}
	
	public boolean isExpired(String token) {
		 Date expiration = getAllClaimsFromToken(token).getPayload().getExpiration();
		 return expiration.before(new Date());  //true->acc is expired
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
