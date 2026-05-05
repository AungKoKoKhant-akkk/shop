package bm.coder.shop.sevices;

import java.util.List;

import org.springframework.stereotype.Service;

import bm.coder.shop.models.Category;

@Service
public interface CategoryService {

    void add(Category category);

    List<Category> all();

    Category get(int id);

    void drop(int id);

    void update(int id, Category category);

    void changeName(int id, String name);

    void changeImage(int id, String image);
    
}
