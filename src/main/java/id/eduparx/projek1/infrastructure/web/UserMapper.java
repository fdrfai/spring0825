package id.eduparx.projek1.infrastructure.web;

import id.eduparx.projek1.domain.model.User;

public class UserMapper {
    private UserMapper() {
    }

    public static UserDto toDto(User p) {
        return new UserDto(
                p.getId(), p.getEmail(), p.getName(),
                p.getPasswordHash(), p.getRoles());
    }
}
