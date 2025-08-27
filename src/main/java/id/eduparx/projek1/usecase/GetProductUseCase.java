package id.eduparx.projek1.usecase;

import id.eduparx.projek1.domain.model.Product;
import id.eduparx.projek1.domain.port.ProductRepositoryPort;

public class GetProductUseCase {
    private final ProductRepositoryPort repo;

    public GetProductUseCase(ProductRepositoryPort repo) {
        this.repo = repo;
    }

    public Product execute(Long id) {
        return repo.findById(id)
                .orElseThrow(
                    () -> new IllegalArgumentException(
                        "Produk Tidak ditemukan"));
    }

}
