package bm.coder.shop.sevices;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import bm.coder.shop.models.AppUser;
import bm.coder.shop.models.Role;

@Service
public interface UserService {

    List<AppUser> all();

    void register(AppUser user);

    void addRole(Long userId, int roleId);

    AppUser get(Long id);

    AppUser findByName(String name);

    boolean drop(Long id);

    void removeRole(Long userId, int roleId);

    public Set<Role> getUserRoles(Long id);
}
