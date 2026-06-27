package petro.security.service;

import petro.security.model.dto.UserProfileDto;
import petro.security.model.request.LoginRequest;
import petro.security.model.request.RegistrationRequest;
import petro.security.model.response.CustomResponse;

public interface AuthService {
    CustomResponse<UserProfileDto> login(LoginRequest loginRequest);

    CustomResponse<UserProfileDto> registration(RegistrationRequest registrationRequest);

    CustomResponse<UserProfileDto> refreshToken(String refreshToken);
}
