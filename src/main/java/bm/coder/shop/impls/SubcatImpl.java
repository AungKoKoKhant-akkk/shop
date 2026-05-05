package bm.coder.shop.impls;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bm.coder.shop.exceptions.SubcatNotFoundException;
import bm.coder.shop.models.Subcat;
import bm.coder.shop.repos.SubcatRepo;
import bm.coder.shop.sevices.SubcatService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class SubcatImpl implements SubcatService {
    @Autowired
    private final SubcatRepo subcatRepo;

    @Override
    public void add(Subcat subcat) {
        subcatRepo.save(subcat);
    }

    @Override
    public List<Subcat> all() {
        return subcatRepo.findAll();
    }

    @Override
    public Subcat get(int id) {
        return subcatRepo.findById(id).orElseThrow(() -> new SubcatNotFoundException("No subcat with that id"));
    }

    @Override
    public void update(int id, Subcat subcat) {
        Subcat dbSubcat = get(id);
        if (dbSubcat != null) {
            dbSubcat.setName(subcat.getName());
            dbSubcat.setImage(subcat.getImage());
            subcatRepo.save(dbSubcat);
        }
    }

    @Override
    public void nameChange(int id, String name) {
        Subcat dbSubcat = get(id);
        if (dbSubcat != null) {
            dbSubcat.setName(name);
            subcatRepo.save(dbSubcat);
        }
    }

    @Override
    public void imageChange(int id, String image) {
        Subcat dbSubcat = get(id);
        if (dbSubcat != null) {
            dbSubcat.setImage(image);
            subcatRepo.save(dbSubcat);
        }
    }

    @Override
    public void drop(int id) {
        Subcat dbSubcat = get(id);
        if (dbSubcat != null) {
            subcatRepo.deleteById(id);
        }
    }
}
