package com.example.auction;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final AuctionService service;
    public UserController(AuctionService service) { this.service = service; }

    @GetMapping
    public List<Model.User> all() { return service.allUsers(); }

    @GetMapping("/{id}")
    public Model.User one(@PathVariable Long id) { return service.getUser(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Model.User create(@RequestBody Model.User data) { return service.createUser(data); }

    @PatchMapping("/{id}")
    public Model.User patch(@PathVariable Long id, @RequestBody Model.User data) { return service.updateUser(id, data); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteUser(id); }
}
