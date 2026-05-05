package bm.coder.shop.dtos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;

import bm.coder.shop.sevices.ImageService;
import lombok.Data;

@Data
public class ChildcatDto {

    @Autowired
    private final ImageService imageService;

    private String name;
    private MultipartFile file;
    private int subcatId;

}
