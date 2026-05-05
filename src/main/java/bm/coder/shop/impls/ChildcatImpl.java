package bm.coder.shop.impls;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bm.coder.shop.exceptions.ChildcatNotFoundException;
import bm.coder.shop.models.Childcat;
import bm.coder.shop.repos.ChildcatRepo;
import bm.coder.shop.sevices.ChildcatService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ChildcatImpl implements ChildcatService {

    @Autowired
    private final ChildcatRepo childcatRepo;

    @Override
    public void add(Childcat childcat) {
        childcatRepo.save(childcat);
    }

    @Override
    public List<Childcat> all() {
        return childcatRepo.findAll();
    }

    @Override
    public Childcat get(int id) {
        return childcatRepo.findById(id).orElseThrow(() -> new ChildcatNotFoundException("No Childcat with that id"));
    }

    @Override
    public void update(int id, Childcat childcat) {
        Childcat dbChildCat = get(id);
        if (dbChildCat != null) {
            dbChildCat.setName(childcat.getName());
            dbChildCat.setImage(childcat.getImage());
            childcatRepo.save(dbChildCat);
        }
    }

    @Override
    public void nameChnage(int id, String name) {
        Childcat dbChildCat = get(id);
        if (dbChildCat != null) {
            dbChildCat.setName(name);
            childcatRepo.save(dbChildCat);
        }
    }

    @Override
    public void imageChange(int id, String image) {
        Childcat dbChildCat = get(id);
        if (dbChildCat != null) {
            dbChildCat.setImage(image);
            childcatRepo.save(dbChildCat);
        }
    }

    @Override
    public void drop(int id) {
        Childcat dbChildCat = get(id);
        if (dbChildCat != null) {
            childcatRepo.deleteById(id);
        }
    }

}
