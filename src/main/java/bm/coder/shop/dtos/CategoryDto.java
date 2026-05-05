package bm.coder.shop.dtos;
import org.springframework.web.multipart.MultipartFile;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CategoryDto {

   private String name;
   private MultipartFile file;

}
