package petro.security.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import petro.security.model.enums.RegistrationStatus;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        imports = {Object.class, RegistrationStatus.class}
)
public interface UserMapper {

}
