package bm.coder.shop.impls;

import java.util.List;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import bm.coder.shop.exceptions.RoleNotFoundException;
import bm.coder.shop.exceptions.UserNotFoundException;
import bm.coder.shop.models.AppUser;
import bm.coder.shop.models.Role;
import bm.coder.shop.repos.RoleRepo;
import bm.coder.shop.repos.UserRepo;
import bm.coder.shop.sevices.UserService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserImpl implements UserService {
    @Autowired
    private final UserRepo userRepo;
    @Autowired
    private final RoleRepo roleRepo;

    @Override
    public void register(AppUser user) {
        userRepo.save(user);
    }

    @Override
    public AppUser get(Long id) {
        return userRepo.findById(id).orElseThrow(() -> new UserNotFoundException("No user with that id"));
    }

    private Role roleById(int id) {
        return roleRepo.findById(id).orElseThrow(() -> new RoleNotFoundException("No Role with that id"));
    }

    @Override
    public void addRole(Long userId, int roleId) {
        AppUser user = get(userId);
        Role role = roleById(roleId);

        if (user != null && role != null) {
            Set<Role> roles = user.getRoles();
            roles.add(role);
            user.setRoles(roles);
            userRepo.save(user);
        }

    }

    @Override
    public void removeRole(Long userId, int roleId) {
        Role role = roleById(roleId);
        AppUser user = get(userId);

        Set<Role> roles = user.getRoles();
        roles.remove(role);
        userRepo.save(user);

    }

    @Override
    public Set<Role> getUserRoles(Long id) {
        AppUser user = get(id);
        return user.getRoles();
    }

    @Override
    public List<AppUser> all() {
        return userRepo.findAll();
    }

    @Override
    public boolean drop(Long id) {
        this.userRepo.deleteById(id);
        return true;
    }

    @Override
    public AppUser findByName(String name) {
        return userRepo.findByName(name);
    }

}
