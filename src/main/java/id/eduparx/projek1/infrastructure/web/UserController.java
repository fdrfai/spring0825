package id.eduparx.projek1.infrastructure.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import id.eduparx.projek1.domain.model.User;
import id.eduparx.projek1.usecase.user.CreateUserUseCase;
import id.eduparx.projek1.usecase.user.DeleteUserUseCase;
import id.eduparx.projek1.usecase.user.GetUserUseCase;
import id.eduparx.projek1.usecase.user.UpdateUserUseCase;
import jakarta.validation.Valid;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final CreateUserUseCase create;
    private final GetUserUseCase get;
    private final UpdateUserUseCase update;
    private final DeleteUserUseCase delete;

    public UserController(CreateUserUseCase create, GetUserUseCase get, UpdateUserUseCase update,
            DeleteUserUseCase delete) {
        this.create = create;
        this.get = get;
        this.update = update;
        this.delete = delete;
    }

    @PostMapping
    public ResponseEntity<UserDto> postMethodName(@RequestBody @Valid UserDto body) {
        User u = create.execute(body.email(), body.name(), body.passwordHash(), body.roles());
        return ResponseEntity.created(URI.create("/api/products" + u.getId())).body(UserMapper.toDto(u));
    }

    @GetMapping("{param}")
    public UserDto get(@PathVariable String param) {
        return UserMapper.toDto(get.execute(param));
    }

    @PutMapping("/{id}")
    public UserDto putMethodName(
            @PathVariable Long id, @RequestBody @Valid UserDto body) {
        return UserMapper.toDto(
                update.execute(id, body.email(), body.name(),
                        body.passwordHash(), body.roles()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {
        delete.execute(id);
        return ResponseEntity.noContent().build();

    }
}
