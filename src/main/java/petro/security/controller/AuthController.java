package petro.security.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import petro.security.model.dto.UserProfileDto;
import petro.security.model.request.LoginRequest;
import petro.security.model.request.RegistrationRequest;
import petro.security.model.response.CustomResponse;
import petro.security.service.AuthService;
import petro.security.utils.ApiUtils;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
@Validated
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<CustomResponse<UserProfileDto>> login(@Valid @RequestBody LoginRequest loginRequest,
                                                                HttpServletResponse response) {
        CustomResponse<UserProfileDto> loginResponse = authService.login(loginRequest);
        Cookie cookie = ApiUtils.createAuthCookie(loginResponse.getBody().getToken());
        response.addCookie(cookie);
        return ResponseEntity.ok(loginResponse);
    }

    @PostMapping("/registration")
    public ResponseEntity<CustomResponse<UserProfileDto>> registration(@Valid @RequestBody RegistrationRequest registrationRequest,
                                                                       HttpServletResponse response) {
        CustomResponse<UserProfileDto> registrationResponse = authService.registration(registrationRequest);
        Cookie cookie = ApiUtils.createAuthCookie(registrationResponse.getBody().getToken());
        response.addCookie(cookie);
        return ResponseEntity.ok(registrationResponse);
    }

    @GetMapping("/refreshToken")
    public ResponseEntity<CustomResponse<UserProfileDto>> refreshToken(@RequestParam String refreshToken,
                                                                       HttpServletResponse response) {
        CustomResponse<UserProfileDto> refreshTokenResponse = authService.refreshToken(refreshToken);
        Cookie cookie = ApiUtils.createAuthCookie(refreshTokenResponse.getBody().getToken());
        response.addCookie(cookie);
        return ResponseEntity.ok(refreshTokenResponse);
    }
}
