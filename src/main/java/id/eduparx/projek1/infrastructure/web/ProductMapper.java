package id.eduparx.projek1.infrastructure.web;

import id.eduparx.projek1.domain.model.Product;

public class ProductMapper {
    private ProductMapper() {
    }

    public static ProductDto toDto(Product p) {
        return new ProductDto(p.getId(), p.getNama(), p.getStok());
    }

}
