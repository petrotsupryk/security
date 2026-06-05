package petro.security.model.constants;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public enum ApiErrorMessage {
    REFRESH_TOKEN_NOT_FOUND_BY_TOKEN("Refresh token not found by token"),
    USER_NOT_FOUND_BY_EMAIL("user not found by email: %s");
    private final String message;

    public String getMessage(Object... args) {
        return String.format(message, args);
    }

}
