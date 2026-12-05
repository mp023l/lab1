package com.example.auction;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/bids")
public class BidController {
    private final AuctionService service;
    public BidController(AuctionService service) { this.service = service; }

    @GetMapping
    public List<Model.Bid> all() { return service.allBids(); }

    @GetMapping("/{id}")
    public Model.Bid one(@PathVariable Long id) { return service.getBid(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Model.Bid create(@RequestBody Model.Bid data) { return service.createBid(data); }

    @PatchMapping("/{id}")
    public Model.Bid patch(@PathVariable Long id, @RequestBody Model.Bid data) { return service.updateBid(id, data); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteBid(id); }
}
