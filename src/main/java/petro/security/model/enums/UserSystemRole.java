package petro.security.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserSystemRole {
    USER("USER"),
    ADMIN("ADMIN"),
    SUPER_ADMIN("SUMER_ADMIN");
    private final String role;
}
