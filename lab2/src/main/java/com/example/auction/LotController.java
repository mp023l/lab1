package com.example.auction;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/auction-lots")
public class LotController {
    private final AuctionService service;
    public LotController(AuctionService service) { this.service = service; }

    @GetMapping
    public List<Model.Lot> all() { return service.allLots(); }

    @GetMapping("/{id}")
    public Model.Lot one(@PathVariable Long id) { return service.getLot(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Model.Lot create(@RequestBody Model.Lot data) { return service.createLot(data); }

    @PatchMapping("/{id}")
    public Model.Lot patch(@PathVariable Long id, @RequestBody Model.Lot data) { return service.updateLot(id, data); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteLot(id); }
}
