package id.eduparx.projek1.domain.model;

// POJO : plan old java object
public class Product {
    private Long id;
    private String nama;
    private Integer stok;
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNama() {
        return nama;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }
    public Integer getStok() {
        return stok;
    }
    public void setStok(Integer stok) {
        this.stok = stok;
    }

    public static Product of(String nama, Integer stok) {
       return new Product(null, nama, stok);
    }
    
    public Product(Long id, String nama, Integer stok) {
        this.id = id;
        this.nama = nama;
        this.stok = stok;
    }
    
}
