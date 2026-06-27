package petro.security.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import petro.security.model.dto.UserProfileDto;
import petro.security.model.request.LoginRequest;
import petro.security.model.request.RegistrationRequest;
import petro.security.model.response.CustomResponse;
import petro.security.repository.RefreshTokenRepository;
import petro.security.repository.RoleRepository;
import petro.security.repository.UserRepository;
import petro.security.security.JwtTokenProvider;
import petro.security.service.AuthService;
import petro.security.service.RefreshTokenService;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final RefreshTokenService refreshTokenService;
    private final RoleRepository roleRepository;


    @Override
    public CustomResponse<UserProfileDto> login(LoginRequest loginRequest) {
        return null;
    }

    @Override
    public CustomResponse<UserProfileDto> registration(RegistrationRequest registrationRequest) {
        return null;
    }

    @Override
    public CustomResponse<UserProfileDto> refreshToken(String refreshToken) {
        return null;
    }
}
