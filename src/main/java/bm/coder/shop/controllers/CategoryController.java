package bm.coder.shop.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import bm.coder.shop.dtos.CategoryDto;
import bm.coder.shop.dtos.Msg;
import bm.coder.shop.models.Category;
import bm.coder.shop.sevices.CategoryService;
import bm.coder.shop.sevices.ImageService;
import lombok.AllArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;

@RestController
@RequestMapping("/admin/cats")
@AllArgsConstructor
public class CategoryController {

    @Autowired
    private final CategoryService catService;
    @Autowired
    private final ImageService imageService;

    @CrossOrigin(origins = "http://localhost:4000")
    @GetMapping("{id}")
    public ResponseEntity<Category> getSingle(@PathVariable int id) {
        Category cat = catService.get(id);
        return ResponseEntity.ok(cat);
    }

    @CrossOrigin(origins = "http://localhost:4000")
    // @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PostMapping
    public ResponseEntity<Msg> addCat(CategoryDto catDto) {

        Category category = new Category();
        category.setName(catDto.getName());
        category.setImage(imageService.saveFile(catDto.getFile()));

        catService.add(category);

        return ResponseEntity.ok(new Msg("Category Save Success", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @PutMapping("{id}")
    public ResponseEntity<Msg> putCat(@PathVariable("id") int id, CategoryDto catDto) {

        Category category = new Category();
        category.setName(catDto.getName());
        category.setImage(imageService.saveFile(catDto.getFile()));

        catService.update(id, category);
        return ResponseEntity.ok(new Msg("Category Updated", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @PatchMapping("name/{id}")
    public ResponseEntity<Msg> patchName(@PathVariable int id, @RequestParam String name) {
        catService.changeName(id, name);
        return ResponseEntity.ok(new Msg("Name Change Success", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @PatchMapping("images/{id}")
    public ResponseEntity<Msg> patchImages(@PathVariable int id, @RequestPart MultipartFile file) {

        String fileName = imageService.saveFile(file);
        catService.changeImage(id, fileName);

        return ResponseEntity.ok(new Msg("Images updated", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @DeleteMapping("{id}")
    public ResponseEntity<Msg> dropCat(@PathVariable int id) {
        catService.drop(id);
        return ResponseEntity.ok(new Msg("Category Dropped!", HttpStatus.OK.value()));
    }

}
