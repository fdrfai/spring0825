package id.eduparx.projek1.usecase;

import id.eduparx.projek1.domain.model.Product;
import id.eduparx.projek1.domain.port.ProductRepositoryPort;
import java.util.List;

public class ListProductsUseCase {
  private final ProductRepositoryPort repo;
  public ListProductsUseCase(ProductRepositoryPort repo){ this.repo = repo; }
  public List<Product> execute(){ return repo.findAll(); }
}