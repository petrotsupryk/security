package petro.security.service;

import petro.security.model.entity.RefreshToken;
import petro.security.model.entity.User;

public interface RefreshTokenService {
    RefreshToken generateOrUpdateRefreshToken(User user);
    RefreshToken validateRefreshToken(String token);
}
