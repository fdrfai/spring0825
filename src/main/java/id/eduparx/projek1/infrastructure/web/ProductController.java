package id.eduparx.projek1.infrastructure.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import id.eduparx.projek1.domain.model.Product;
import id.eduparx.projek1.usecase.CreateProductUseCase;
import id.eduparx.projek1.usecase.DeleteProductUseCase;
import id.eduparx.projek1.usecase.GetProductUseCase;
import id.eduparx.projek1.usecase.ListProductsUseCase;
import id.eduparx.projek1.usecase.UpdateProductUseCase;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final CreateProductUseCase create;
    private final GetProductUseCase get;
    private final ListProductsUseCase list;
    private final UpdateProductUseCase update;
    private final DeleteProductUseCase delete;

    public ProductController(CreateProductUseCase create, GetProductUseCase get, ListProductsUseCase list,
            UpdateProductUseCase update, DeleteProductUseCase delete) {
        this.create = create;
        this.get = get;
        this.list = list;
        this.update = update;
        this.delete = delete;
    }

    @PostMapping
    public ResponseEntity<ProductDto> create(@RequestBody @Valid ProductDto body) {
        Product p = create.execute(body.nama(), body.stok());

        // BE menginfokan url detail hasil simpan data
        return ResponseEntity.created(URI.create("/api/products/" + p.getId())).body(ProductMapper.toDto(p));
    }

    @GetMapping("/{id}")
    public ProductDto get(@PathVariable Long id) {
        return ProductMapper.toDto(get.execute(id));
    }

    @GetMapping
    public List<ProductDto> list() {
        return list.execute().stream()
        .map(ProductMapper::toDto)
                .toList();
    }

    @PutMapping("/{id}")
    public ProductDto update(@PathVariable("id") Long id,
            @RequestBody  @Valid ProductDto body) {
        return ProductMapper.toDto(
            update.execute(id,body.nama(),body.stok())
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        delete.execute(id);
        return ResponseEntity.noContent().build();
    }
}
