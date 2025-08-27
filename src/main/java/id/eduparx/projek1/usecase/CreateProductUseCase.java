package id.eduparx.projek1.usecase;

import id.eduparx.projek1.domain.model.Product;
import id.eduparx.projek1.domain.port.ProductRepositoryPort;

public class CreateProductUseCase {
    private final ProductRepositoryPort repo;

    public CreateProductUseCase(ProductRepositoryPort repo){
        this.repo = repo;
    }

    public Product execute(String nama, Integer stok){
        if(nama == null || nama.isBlank())
            throw new IllegalArgumentException("Nama Wajib Diisi");
        
        if(stok == null || stok< 0)
            throw new IllegalArgumentException("Stok tidak sesuai");

        return repo.save(Product.of(nama,stok));        
    }
    
}
