package id.eduparx.projek1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import id.eduparx.projek1.domain.port.ProductRepositoryPort;
import id.eduparx.projek1.infrastructure.persistence.ProductRepositoryAdapter;
import id.eduparx.projek1.infrastructure.persistence.SpringDataProductRepository;
import id.eduparx.projek1.usecase.CreateProductUseCase;
import id.eduparx.projek1.usecase.DeleteProductUseCase;
import id.eduparx.projek1.usecase.GetProductUseCase;
import id.eduparx.projek1.usecase.ListProductsUseCase;
import id.eduparx.projek1.usecase.UpdateProductUseCase;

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

}
