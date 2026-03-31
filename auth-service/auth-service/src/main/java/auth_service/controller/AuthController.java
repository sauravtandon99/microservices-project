package auth_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import auth_service.dto.AuthRequest;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@PostMapping("/login")
	public String login(@RequestBody AuthRequest request) {
		if("Saurav".equals(request.getUsername()) && "1234"
				.equals(request.getPassword())) {
			return "Login Success";
		}else {
			throw new RuntimeException("Invalid Credential");
		}
	}

}
