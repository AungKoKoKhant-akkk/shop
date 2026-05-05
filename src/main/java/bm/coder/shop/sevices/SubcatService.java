package bm.coder.shop.sevices;

import java.util.List;

import org.springframework.stereotype.Service;

import bm.coder.shop.models.Subcat;

@Service
public interface SubcatService {
    void add(Subcat subcat);

    List<Subcat> all();

    Subcat get(int id);

    void update(int id, Subcat subcat);

    void nameChange(int id, String name);

    void imageChange(int id, String image);

    void drop(int id);
}
