package com.example.auction;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/auction-deals")
public class DealController {
    private final AuctionService service;
    public DealController(AuctionService service) { this.service = service; }

    @GetMapping
    public List<Model.Deal> all() { return service.allDeals(); }

    @GetMapping("/{id}")
    public Model.Deal one(@PathVariable Long id) { return service.getDeal(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Model.Deal create(@RequestBody Model.Deal data) { return service.createDeal(data); }

    @PatchMapping("/{id}")
    public Model.Deal patch(@PathVariable Long id, @RequestBody Model.Deal data) { return service.updateDeal(id, data); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteDeal(id); }
}
