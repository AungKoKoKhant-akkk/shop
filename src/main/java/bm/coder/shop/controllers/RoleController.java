package bm.coder.shop.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bm.coder.shop.dtos.Msg;
import bm.coder.shop.models.Role;
import bm.coder.shop.sevices.RoleService;

@RestController
@RequestMapping("/admin/roles")
public class RoleController {

    @Autowired
    RoleService roleService;

    @CrossOrigin(origins = "http://localhost:4000")
    @PostMapping
    public ResponseEntity<Msg> save(String name) {
        Role role = new Role();
        System.out.println("Role name is " + name);
        role.setName(name);
        roleService.add(role);
        return ResponseEntity.ok(new Msg("Role Save Success", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @GetMapping
    public ResponseEntity<List<Role>> all() {
        return ResponseEntity.ok(roleService.all());
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @GetMapping("{id}")
    public ResponseEntity<Role> get(@PathVariable int id) {
        return ResponseEntity.ok(roleService.get(id));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @PatchMapping("{id}")
    public ResponseEntity<Msg> update(@PathVariable int id, String name) {
        Role role = new Role();
        role.setName(name);
        roleService.update(id, role);
        return ResponseEntity.ok(new Msg("Role Updated", HttpStatus.OK.value()));
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @DeleteMapping("{id}")
    public ResponseEntity<Msg> drop(@PathVariable int id) {
        roleService.drop(id);
        return ResponseEntity.ok(new Msg("Role Deleted", HttpStatus.OK.value()));
    }
}
