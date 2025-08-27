package id.eduparx.projek1.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import id.eduparx.projek1.domain.model.User;
import id.eduparx.projek1.domain.port.UserRepositoryPort;
import id.eduparx.projek1.infrastructure.web.UserMapper;

public class UserRepositoryAdapter implements UserRepositoryPort {
    private final SpringDataUserRepository jpa;

    public UserRepositoryAdapter(SpringDataUserRepository jpa) {
        this.jpa = jpa;
    }

    private static User toDomain(UserJpaEntity e) {
        return new User(
                e.getId(), e.getEmail(), e.getName(),
                e.getPasswordHash(), e.getRoles());
    }

    private static UserJpaEntity toEntity(User d) {
        return new UserJpaEntity(
                d.getId(), d.getEmail(), d.getName(),
                d.getPasswordHash(), d.getRoles());
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);

    }

    @Override
    public boolean existsByEmail(String email) {
        return jpa.existsByEmail(email);
    }

    @Override
    public boolean existsById(Long id) {
        return jpa.existsById(id);
    }

    @Override
    public List<User> findAll() {
        return jpa.findAll().stream()
                .map(UserRepositoryAdapter::toDomain).toList();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpa.findByEmail(email)
                .map(UserRepositoryAdapter::toDomain);
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpa.findById(id).map(UserRepositoryAdapter::toDomain);
    }

    @Override
    public Optional<User> findByName(String name) {
        return jpa.findByName(name)
                .map(UserRepositoryAdapter::toDomain);
    }

    @Override
    public User save(User user) {
        UserJpaEntity saved = jpa.save(
                UserRepositoryAdapter.toEntity(user));
        return UserRepositoryAdapter.toDomain(saved);
    }
}
