package com.example.auction;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/collectible-items")
public class ItemController {
    private final AuctionService service;
    public ItemController(AuctionService service) { this.service = service; }

    @GetMapping
    public List<Model.Item> all() { return service.allItems(); }

    @GetMapping("/{id}")
    public Model.Item one(@PathVariable Long id) { return service.getItem(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Model.Item create(@RequestBody Model.Item data) { return service.createItem(data); }

    @PatchMapping("/{id}")
    public Model.Item patch(@PathVariable Long id, @RequestBody Model.Item data) { return service.updateItem(id, data); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteItem(id); }
}
