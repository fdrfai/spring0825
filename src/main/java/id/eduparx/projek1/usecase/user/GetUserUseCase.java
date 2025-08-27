package id.eduparx.projek1.usecase.user;

import id.eduparx.projek1.domain.model.User;
import id.eduparx.projek1.domain.port.UserRepositoryPort;

public class GetUserUseCase {
    private final UserRepositoryPort repo;

    public GetUserUseCase(UserRepositoryPort repo) {
        this.repo = repo;
    }
    
    public User execute(String param){
        if(repo.existsByEmail(param)){
            return repo.findByEmail(param).orElseThrow(
                ()->new IllegalArgumentException("User by Email tidak ditemukan")
            );
        }
        else if(repo.existsById(Long.valueOf(param))){
            return repo.findById(Long.valueOf(param)).orElseThrow(
                ()->new IllegalArgumentException("User by ID tidak ditemukan")
            );
        }else{
            throw new IllegalArgumentException("User tidak ditemukan");
        }
    }
    
}
