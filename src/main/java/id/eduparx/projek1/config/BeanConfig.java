package id.eduparx.projek1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import id.eduparx.projek1.domain.port.ProductRepositoryPort;
import id.eduparx.projek1.domain.port.UserRepositoryPort;
import id.eduparx.projek1.infrastructure.persistence.ProductRepositoryAdapter;
import id.eduparx.projek1.infrastructure.persistence.SpringDataProductRepository;
import id.eduparx.projek1.infrastructure.persistence.SpringDataUserRepository;
import id.eduparx.projek1.infrastructure.persistence.UserRepositoryAdapter;
import id.eduparx.projek1.usecase.CreateProductUseCase;
import id.eduparx.projek1.usecase.DeleteProductUseCase;
import id.eduparx.projek1.usecase.GetProductUseCase;
import id.eduparx.projek1.usecase.ListProductsUseCase;
import id.eduparx.projek1.usecase.UpdateProductUseCase;
import id.eduparx.projek1.usecase.user.CreateUserUseCase;
import id.eduparx.projek1.usecase.user.DeleteUserUseCase;
import id.eduparx.projek1.usecase.user.GetUserUseCase;
import id.eduparx.projek1.usecase.user.UpdateUserUseCase;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class BeanConfig {
    @Bean
    ProductRepositoryPort productRepositoryPort(
            SpringDataProductRepository jpa) {
        return new ProductRepositoryAdapter(jpa);
    }

    @Bean
    CreateProductUseCase createProductUseCase(
            ProductRepositoryPort repo) {
        return new CreateProductUseCase(repo);
    }

    @Bean
    GetProductUseCase getProductUseCase(
            ProductRepositoryPort repo) {
        return new GetProductUseCase(repo);
    }

    @Bean
    ListProductsUseCase listProductsUseCase(ProductRepositoryPort repo) {
        return new ListProductsUseCase(repo);
    }

    @Bean
    UpdateProductUseCase updateProductUseCase(ProductRepositoryPort repo) {
        return new UpdateProductUseCase(repo);
    }

    @Bean
    DeleteProductUseCase deleteProductUseCase(ProductRepositoryPort repo) {
        return new DeleteProductUseCase(repo);
    }

    @Bean
    UserRepositoryPort userRepositoryPort(
            SpringDataUserRepository jpa) {
        return new UserRepositoryAdapter(jpa);
    }

    @Bean
    PasswordEncoder PasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    CreateUserUseCase createUserUseCase(UserRepositoryPort repo,
            PasswordEncoder encoder) {
        return new CreateUserUseCase(repo, encoder);
    }

    @Bean
    GetUserUseCase getUserUseCase(UserRepositoryPort repo) {
        return new GetUserUseCase(repo);
    }
    
    @Bean
    UpdateUserUseCase updateUserUseCase(UserRepositoryPort repo) {
        return new UpdateUserUseCase(repo);
    }

    @Bean
    DeleteUserUseCase deleteUserUseCase(UserRepositoryPort repo) {
        return new DeleteUserUseCase(repo);
    }

}
