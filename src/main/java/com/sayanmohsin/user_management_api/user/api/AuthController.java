package com.sayanmohsin.user_management_api.user.api;

import com.sayanmohsin.user_management_api.user.application.UserService;
import com.sayanmohsin.user_management_api.user.domain.User;
import com.sayanmohsin.user_management_api.user.dto.LoginRequestDTO;
import com.sayanmohsin.user_management_api.user.dto.SignupRequestDTO;
import com.sayanmohsin.user_management_api.user.dto.UserResponseDTO;
import com.sayanmohsin.user_management_api.security.JwtUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Auth API", description = "Operations for signup, login, and current user info")
public class AuthController {

    private final UserService userService;
    private final JwtUtils jwtUtils;

    public AuthController(UserService userService, JwtUtils jwtUtils) {
        this.userService = userService;
        this.jwtUtils = jwtUtils;
    }

    @Operation(summary = "Signup a new user")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User created successfully"),
            @ApiResponse(responseCode = "409", description = "Username already taken")
    })
    @PostMapping("/signup")
    public Map<String, Object> signup(@RequestBody SignupRequestDTO signupRequest) {
        User user = userService.signup(signupRequest.getUsername(), signupRequest.getPassword());
        String token = jwtUtils.generateToken(user.getUsername());

        return Map.of(
                "id", user.getId(),
                "username", user.getUsername(),
                "token", token
        );
    }

    @Operation(summary = "Login with username/password")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login successful"),
            @ApiResponse(responseCode = "400", description = "Invalid password"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequestDTO loginRequest) {
        User user = userService.login(loginRequest.getUsername(), loginRequest.getPassword());
        String token = jwtUtils.generateToken(user.getUsername());

        return Map.of(
                "id", user.getId(),
                "username", user.getUsername(),
                "token", token
        );
    }

    @Operation(summary = "Get current authenticated user info",
            security = @SecurityRequirement(name = "bearerAuth"))
    @GetMapping("/me")
    public UserResponseDTO me(Authentication authentication) {
        String username = authentication.getName();
        User user = userService.getByUsername(username);
        return new UserResponseDTO(user.getId(), user.getUsername());
    }
}