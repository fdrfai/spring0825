package id.eduparx.projek1.usecase.user;

import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;

import id.eduparx.projek1.domain.model.User;
import id.eduparx.projek1.domain.port.UserRepositoryPort;

public class CreateUserUseCase {
    private final UserRepositoryPort repo;
    private final PasswordEncoder encoder;

    public CreateUserUseCase(UserRepositoryPort repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public User execute(String email, String name, String rawPassword, Set<String> roles) {
        if (repo.existsByEmail(email))
            throw new IllegalArgumentException("Email sudah ada");
        String hashPassword = encoder.encode(rawPassword);
        return repo.save(new User(email, name, hashPassword, roles));

    }

}
