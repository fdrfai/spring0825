package id.eduparx.projek1.usecase.user;

import id.eduparx.projek1.domain.port.UserRepositoryPort;

public class DeleteUserUseCase {
    private final UserRepositoryPort repo;

    public DeleteUserUseCase(UserRepositoryPort repo) {
        this.repo = repo;
    }

    public void execute(Long id) {
        if (!repo.existsById(id)) {
            throw new IllegalArgumentException(
                    "User Tidak Ditemukan");
        }
            repo.deleteById(id);
    }

}
