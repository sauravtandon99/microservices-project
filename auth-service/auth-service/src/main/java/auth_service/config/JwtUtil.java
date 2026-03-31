package auth_service.config;

import java.util.Date;

import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
	
	private final String SECRET ="my-secret-key";
	
	private final long EXPIRATION_TIME=1000*60*30;
	
	public String generateToken(String username) {
		
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()
						+ EXPIRATION_TIME))
				.signWith(SignatureAlgorith.HS256,SECRET)
				.compact();
	}

}
