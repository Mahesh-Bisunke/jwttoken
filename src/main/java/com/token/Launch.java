package com.token;

import io.jsonwebtoken.Jwts;

import javax.crypto.SecretKey;
import java.util.Base64;

public class Launch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		SecretKey key = Jwts.SIG.HS512.key().build();
		String encodeToString = Base64.getEncoder().encodeToString(key.getEncoded());
		System.out.println(encodeToString);

	}

}
