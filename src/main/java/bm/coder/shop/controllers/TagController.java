package bm.coder.shop.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import bm.coder.shop.dtos.Msg;
import bm.coder.shop.dtos.TagDto;
import bm.coder.shop.models.Tag;
import bm.coder.shop.sevices.ImageService;
import bm.coder.shop.sevices.TagService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/admin/tags")
@AllArgsConstructor
public class TagController {

    @Autowired
    private final TagService tagService;
    @Autowired
    private final ImageService imageService;

    @CrossOrigin(origins = "http://localhost:4000")
    @GetMapping("{id}")
    public ResponseEntity<Tag> getSingle(@PathVariable int id) {
        Tag cat = tagService.get(id);
        return ResponseEntity.ok(cat);
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @PostMapping
    public ResponseEntity<Msg> addCat(TagDto tagDto) {
        Tag tag = new Tag();
        tag.setName(tagDto.getName());
        tag.setImage(imageService.saveFile(tagDto.getFile()));

        tagService.add(tag);

        return ResponseEntity.ok(new Msg("Tag Save Success", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @PutMapping("{id}")
    public ResponseEntity<Msg> putCat(@PathVariable int id, TagDto tagDto) {

        Tag tag = new Tag();
        tag.setName(tagDto.getName());
        tag.setImage(imageService.saveFile(tagDto.getFile()));

        tagService.update(id, tag);
        return ResponseEntity.ok(new Msg("Tag Updated", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @PatchMapping("name/{id}")
    public ResponseEntity<Msg> patchName(@PathVariable int id, @RequestParam String name) {
        tagService.nameChnage(id, name);
        return ResponseEntity.ok(new Msg("Name Change Success", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @PatchMapping("images/{id}")
    public ResponseEntity<Msg> patchImages(@PathVariable int id, @RequestPart MultipartFile file) {

        String fileName = imageService.saveFile(file);
        tagService.imageChange(id, fileName);

        return ResponseEntity.ok(new Msg("Images updated", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @DeleteMapping("{id}")
    public ResponseEntity<Msg> dropCat(@PathVariable int id) {
        tagService.drop(id);
        return ResponseEntity.ok(new Msg("Tag Dropped!", HttpStatus.OK.value()));
    }

}
