package bm.coder.shop.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bm.coder.shop.models.AppUser;
import bm.coder.shop.sevices.UserService;
import lombok.AllArgsConstructor;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/admin/users")
@AllArgsConstructor
public class UserController {
    @Autowired
    private final UserService userService;

    @CrossOrigin(origins = "http://localhost:4000")
    @GetMapping
    public ResponseEntity<List<AppUser>> all() {
        List<AppUser> users = userService.all();
        System.out.println(users);
        return ResponseEntity.ok(users);
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @GetMapping("{id}")
    public ResponseEntity<AppUser> getUser(@PathVariable Long id) {
        AppUser user = userService.get(id);
        return ResponseEntity.ok(user);
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @PatchMapping("add/role/{userId}/{roleId}")
    public ResponseEntity<Void> addRole(@PathVariable Long userId, @PathVariable int roleId) {
        System.out.println("Add Role " + userId + " role Idv" + roleId);
        userService.addRole(userId, roleId);
        return ResponseEntity.ok().build();
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @PatchMapping("remove/role/{userId}/{roleId}")
    public ResponseEntity<Void> removeRole(@PathVariable Long userId, @PathVariable int roleId) {
        userService.removeRole(userId, roleId);
        return ResponseEntity.ok().build();
    }

    @CrossOrigin(origins = "http://localhost:4000")
    @DeleteMapping("{id}")
    public ResponseEntity<Boolean> removeRole(@PathVariable Long id) {
        userService.drop(id);
        return ResponseEntity.ok(true);
    }

}
