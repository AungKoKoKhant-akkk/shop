package bm.coder.shop.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bm.coder.shop.dtos.Msg;
import bm.coder.shop.dtos.ProductDto;
import bm.coder.shop.models.Product;
import bm.coder.shop.sevices.CategoryService;
import bm.coder.shop.sevices.ChildcatService;
import bm.coder.shop.sevices.ImageService;
import bm.coder.shop.sevices.ProductService;
import bm.coder.shop.sevices.SubcatService;
import bm.coder.shop.sevices.TagService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/admin/products")
@AllArgsConstructor
public class ProductController {

    @Autowired
    private final ProductService productService;
    @Autowired
    private final ImageService imageService;

    @Autowired
    private final CategoryService catService;
    @Autowired
    private final SubcatService subcatService;
    @Autowired
    private final ChildcatService childcatService;
    @Autowired
    private final TagService tagService;

    @CrossOrigin(origins = "http://localhost:4000")
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.get(id);
        return ResponseEntity.ok(product);  
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.all();
        return ResponseEntity.ok(products);
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @PostMapping
    public ResponseEntity<Msg> addProduct(ProductDto productDto) {

        Product product = new Product();
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setImages(imageService.saveFiles(productDto.getFiles()));
        product.setCategory(catService.get(productDto.getCatId()));
        product.setSubcat(subcatService.get(productDto.getSubcatId()));
        product.setChildcat(childcatService.get(productDto.getChildcatId()));
        product.setTag(tagService.get(productDto.getTagId()));

        productService.add(product);
        return ResponseEntity.ok(new Msg("Product Save Success", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @PutMapping("/{id}")
    public ResponseEntity<Msg> updateProduct(@PathVariable Long id, ProductDto productDto) {
        Product product = new Product();
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setImages(imageService.saveFiles(productDto.getFiles()));
        product.setCategory(catService.get(productDto.getCatId()));
        product.setSubcat(subcatService.get(productDto.getSubcatId()));
        product.setChildcat(childcatService.get(productDto.getChildcatId()));
        product.setTag(tagService.get(productDto.getTagId()));

        productService.update(id, product);
        return ResponseEntity.ok(new Msg("Product Update Success", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @DeleteMapping("/{id}/delete")
    public ResponseEntity<Msg> deleteProduct(Long id) {
        productService.drop(id);
        return ResponseEntity.ok(new Msg("Product Delete Success", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @GetMapping("/category/{id}")
    public ResponseEntity<List<Product>> getProductsByCategoryId(int id) {
        List<Product> products = productService.byCatId(id);
        return ResponseEntity.ok(products);
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @GetMapping("/subcategory/{id}")
    public ResponseEntity<List<Product>> getProductsBySubcategoryId(int id) {
        List<Product> products = productService.bySubcatId(id);
        return ResponseEntity.ok(products);
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @GetMapping("/childcategory/{id}")
    public ResponseEntity<List<Product>> getProductsByChildCategoryId(int id) {
        List<Product> products = productService.byChildcatId(id);
        return ResponseEntity.ok(products);
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @GetMapping("/tag/{id}")
    public ResponseEntity<List<Product>> getProductsByTagId(int id) {
        List<Product> products = productService.byTagId(id);
        return ResponseEntity.ok(products);
    }

}
