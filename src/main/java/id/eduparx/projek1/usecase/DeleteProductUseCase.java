package id.eduparx.projek1.usecase;

import id.eduparx.projek1.domain.port.ProductRepositoryPort;

public class DeleteProductUseCase {
    private final ProductRepositoryPort repo;

    public DeleteProductUseCase(ProductRepositoryPort repo) {
        this.repo = repo;
    }

    public void execute(Long id) {
        if (!repo.existsById(id))
            throw new IllegalArgumentException("Produk tidak ditemukan");
        repo.deleteById(id);
    }
}
