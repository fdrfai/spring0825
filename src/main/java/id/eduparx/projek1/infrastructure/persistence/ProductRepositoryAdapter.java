package id.eduparx.projek1.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import id.eduparx.projek1.domain.model.Product;
import id.eduparx.projek1.domain.port.ProductRepositoryPort;
import jakarta.transaction.Transactional;

public class ProductRepositoryAdapter implements ProductRepositoryPort {
    private final SpringDataProductRepository jpa;

    public ProductRepositoryAdapter(SpringDataProductRepository jpa) {
        this.jpa = jpa;
    }

    private static Product toDomain(ProductJpaEntity e) {
        return new Product(e.getId(), e.getNama(), e.getStok());
    }

    private static ProductJpaEntity toEntity(Product d) {
        return new ProductJpaEntity(d.getId(), d.getNama(), d.getStok());
    }

    @Override
    @Transactional // jika program gagal commit, maka otomatis rollback
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpa.existsById(id);
    }

    @Override
    public List<Product> findAll() {
        return jpa.findAll().stream().map(
            ProductRepositoryAdapter::toDomain).toList();
    }

    @Override
    public Optional<Product> findById(Long id) {
        return jpa.findById(id).map(ProductRepositoryAdapter::toDomain);
    }

    @Override
    public Product save(Product p) {
        return toDomain(jpa.save(toEntity(p)));
    }

}
