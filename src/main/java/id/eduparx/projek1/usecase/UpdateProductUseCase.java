package id.eduparx.projek1.usecase;

import id.eduparx.projek1.domain.model.Product;
import id.eduparx.projek1.domain.port.ProductRepositoryPort;

public class UpdateProductUseCase {
  private final ProductRepositoryPort repo;
  public UpdateProductUseCase(ProductRepositoryPort repo){ 
    this.repo = repo; 
  }

  public Product execute(Long id, String nama, Integer stok){
    Product p = repo.findById(id).orElseThrow(
        () -> new IllegalArgumentException("Produk tidak ditemukan"));
    if(nama!=null && !nama.isBlank()) p.setNama(nama);
    if(stok!=null && stok>=0) p.setStok(stok);
    return repo.save(p);
  }
}