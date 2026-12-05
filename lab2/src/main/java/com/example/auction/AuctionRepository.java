package com.example.auction;

import java.util.*;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Repository
public class AuctionRepository {
    private long sequence = 0;
    public long nextId() { return ++sequence; }

    private final Map<Long, Model.User> users = new LinkedHashMap<>();
    public List<Model.User> allUsers() { return new ArrayList<>(users.values()); }
    public Model.User getUser(Long id) {
        Model.User value = users.get(id);
        if (value == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        return value;
    }
    public Model.User saveUser(Model.User value) {
        users.put(value.id(), value);
        return value;
    }
    public void deleteUser(Long id) { users.remove(id); }

    private final Map<Long, Model.Item> items = new LinkedHashMap<>();
    public List<Model.Item> allItems() { return new ArrayList<>(items.values()); }
    public Model.Item getItem(Long id) {
        Model.Item value = items.get(id);
        if (value == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found");
        return value;
    }
    public Model.Item saveItem(Model.Item value) {
        items.put(value.id(), value);
        return value;
    }
    public void deleteItem(Long id) { items.remove(id); }

    private final Map<Long, Model.Lot> lots = new LinkedHashMap<>();
    public List<Model.Lot> allLots() { return new ArrayList<>(lots.values()); }
    public Model.Lot getLot(Long id) {
        Model.Lot value = lots.get(id);
        if (value == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Lot not found");
        return value;
    }
    public Model.Lot saveLot(Model.Lot value) {
        lots.put(value.id(), value);
        return value;
    }
    public void deleteLot(Long id) { lots.remove(id); }

    private final Map<Long, Model.Bid> bids = new LinkedHashMap<>();
    public List<Model.Bid> allBids() { return new ArrayList<>(bids.values()); }
    public Model.Bid getBid(Long id) {
        Model.Bid value = bids.get(id);
        if (value == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Bid not found");
        return value;
    }
    public Model.Bid saveBid(Model.Bid value) {
        bids.put(value.id(), value);
        return value;
    }
    public void deleteBid(Long id) { bids.remove(id); }

    private final Map<Long, Model.Deal> deals = new LinkedHashMap<>();
    public List<Model.Deal> allDeals() { return new ArrayList<>(deals.values()); }
    public Model.Deal getDeal(Long id) {
        Model.Deal value = deals.get(id);
        if (value == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Deal not found");
        return value;
    }
    public Model.Deal saveDeal(Model.Deal value) {
        deals.put(value.id(), value);
        return value;
    }
    public void deleteDeal(Long id) { deals.remove(id); }
}
