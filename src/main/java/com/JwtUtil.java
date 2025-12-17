package com;

import java.util.Date;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

public class JwtUtil {
	
	private static String secretKey = "mysecretkey";
	private static long expirationTime = 1000 * 60;
	private static Algorithm algorithm = Algorithm.HMAC256(secretKey);
	
	public static String generateToken(String userName) {
		return JWT.create().withSubject(userName)
				.withIssuedAt(new Date())
				.withExpiresAt(new Date(System.currentTimeMillis()+expirationTime))
				.sign(algorithm);
	}
	
	public static String extractUsername(String token) { 
		
		JWTVerifier verifier = JWT.require(algorithm).build();
		
		DecodedJWT decodedjwt = verifier.verify(token);
		
		return decodedjwt.getSubject(); 
	} 
 
}
