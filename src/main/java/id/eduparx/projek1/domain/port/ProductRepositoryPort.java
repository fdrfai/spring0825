package id.eduparx.projek1.domain.port;

import java.util.List;
import java.util.Optional;

import id.eduparx.projek1.domain.model.Product;

public interface ProductRepositoryPort {
    Product save(Product p);
    Optional<Product> findById(Long id);
    List<Product> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
}
