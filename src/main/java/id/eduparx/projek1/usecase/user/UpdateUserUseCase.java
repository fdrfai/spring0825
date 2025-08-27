package id.eduparx.projek1.usecase.user;

import java.util.Set;

import id.eduparx.projek1.domain.model.Product;
import id.eduparx.projek1.domain.model.User;
import id.eduparx.projek1.domain.port.UserRepositoryPort;

public class UpdateUserUseCase {
  private final UserRepositoryPort repo;

  public UpdateUserUseCase(UserRepositoryPort repo) {
    this.repo = repo;
  }

  public User execute(Long id, String email, String name, String passwordRaw, Set<String> roles) {
    User p = repo.findById(id).orElseThrow(
        () -> new IllegalArgumentException("User tidak ditemukan"));

    if (email != null && !email.isBlank() && name != null && !name.isBlank() &&
        passwordRaw != null && !passwordRaw.isBlank() && roles != null && !roles.isEmpty()) {
      p.setEmail(email);
      p.setName(name);
      p.setPasswordHash(passwordRaw);
      p.setRoles(roles);
      return repo.save(p);
    } else {
      throw new IllegalArgumentException("Data tidak lengkap");
    }
  }
}