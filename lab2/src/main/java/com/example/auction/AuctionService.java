package com.example.auction;

import java.util.*;
import java.time.Instant;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuctionService {
    private final AuctionRepository repository;
    public AuctionService(AuctionRepository repository) { this.repository = repository; }

    private void check(boolean valid, String message) {
        if (!valid) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }

    public synchronized List<Model.User> allUsers() { return repository.allUsers(); }
    public synchronized Model.User getUser(Long id) { return repository.getUser(id); }
    public synchronized Model.User createUser(Model.User data) {
        return saveUser(new Model.User(repository.nextId(), data.name(), data.email()));
    }
    public synchronized Model.User updateUser(Long id, Model.User data) {
        Model.User old = repository.getUser(id);
        return saveUser(new Model.User(id, data.name() != null ? data.name() : old.name(), data.email() != null ? data.email() : old.email()));
    }
    private Model.User saveUser(Model.User value) {
        check(value.name() != null && !value.name().isBlank(), "Required: name");
        check(value.email() != null && !value.email().isBlank(), "Required: email");
        return repository.saveUser(value);
    }
    public synchronized void deleteUser(Long id) {
        repository.getUser(id);
        for (Model.Item child : repository.allItems()) {
            if (child.ownerId().equals(id)) deleteItem(child.id());
        }
        for (Model.Bid child : repository.allBids()) {
            if (child.userId().equals(id)) deleteBid(child.id());
        }
        repository.deleteUser(id);
    }

    public synchronized List<Model.Item> allItems() { return repository.allItems(); }
    public synchronized Model.Item getItem(Long id) { return repository.getItem(id); }
    public synchronized Model.Item createItem(Model.Item data) {
        return saveItem(new Model.Item(repository.nextId(), data.description(), data.ownerId(), data.condition()));
    }
    public synchronized Model.Item updateItem(Long id, Model.Item data) {
        Model.Item old = repository.getItem(id);
        return saveItem(new Model.Item(id, data.description() != null ? data.description() : old.description(), data.ownerId() != null ? data.ownerId() : old.ownerId(), data.condition() != null ? data.condition() : old.condition()));
    }
    private Model.Item saveItem(Model.Item value) {
        check(value.description() != null && !value.description().isBlank(), "Required: description");
        check(value.ownerId() != null, "Required: ownerId");
        check(value.condition() != null && !value.condition().isBlank(), "Required: condition");
        repository.getUser(value.ownerId());
        return repository.saveItem(value);
    }
    public synchronized void deleteItem(Long id) {
        repository.getItem(id);
        for (Model.Lot child : repository.allLots()) {
            if (child.itemId().equals(id)) deleteLot(child.id());
        }
        repository.deleteItem(id);
    }

    public synchronized List<Model.Lot> allLots() { return repository.allLots(); }
    public synchronized Model.Lot getLot(Long id) { return repository.getLot(id); }
    public synchronized Model.Lot createLot(Model.Lot data) {
        return saveLot(new Model.Lot(repository.nextId(), data.itemId(), data.startPrice(), data.step(), data.startTime(), data.endTime(), data.status()));
    }
    public synchronized Model.Lot updateLot(Long id, Model.Lot data) {
        Model.Lot old = repository.getLot(id);
        return saveLot(new Model.Lot(id, data.itemId() != null ? data.itemId() : old.itemId(), data.startPrice() != null ? data.startPrice() : old.startPrice(), data.step() != null ? data.step() : old.step(), data.startTime() != null ? data.startTime() : old.startTime(), data.endTime() != null ? data.endTime() : old.endTime(), data.status() != null ? data.status() : old.status()));
    }
    private Model.Lot saveLot(Model.Lot value) {
        check(value.itemId() != null, "Required: itemId");
        check(value.startPrice() != null, "Required: startPrice");
        check(value.step() != null, "Required: step");
        check(value.startTime() != null, "Required: startTime");
        check(value.endTime() != null, "Required: endTime");
        check(value.status() != null && !value.status().isBlank(), "Required: status");
        repository.getItem(value.itemId());
        check(value.startPrice().signum() > 0 && value.step().signum() > 0, "Prices must be positive");
        check(value.endTime().isAfter(value.startTime()), "Invalid dates");
        check(Set.of("OPEN", "CLOSED", "CANCELLED").contains(value.status()), "Invalid status");
        return repository.saveLot(value);
    }
    public synchronized void deleteLot(Long id) {
        repository.getLot(id);
        for (Model.Deal child : repository.allDeals()) {
            if (child.lotId().equals(id)) deleteDeal(child.id());
        }
        for (Model.Bid child : repository.allBids()) {
            if (child.lotId().equals(id)) deleteBid(child.id());
        }
        repository.deleteLot(id);
    }

    public synchronized List<Model.Bid> allBids() { return repository.allBids(); }
    public synchronized Model.Bid getBid(Long id) { return repository.getBid(id); }
    public synchronized Model.Bid createBid(Model.Bid data) {
        return saveBid(new Model.Bid(repository.nextId(), data.lotId(), data.userId(), data.amount(), Instant.now()));
    }
    public synchronized Model.Bid updateBid(Long id, Model.Bid data) {
        Model.Bid old = repository.getBid(id);
        return saveBid(new Model.Bid(id, data.lotId() != null ? data.lotId() : old.lotId(), data.userId() != null ? data.userId() : old.userId(), data.amount() != null ? data.amount() : old.amount(), old.time()));
    }
    private Model.Bid saveBid(Model.Bid value) {
        check(value.lotId() != null, "Required: lotId");
        check(value.userId() != null, "Required: userId");
        check(value.amount() != null, "Required: amount");
        check(value.time() != null, "Required: time");
        repository.getLot(value.lotId());
        repository.getUser(value.userId());
        check(value.amount().signum() > 0, "Amount must be positive");
        for (Model.Deal deal : repository.allDeals()) {
            if (deal.winningBidId().equals(value.id())) {
                check(deal.lotId().equals(value.lotId()) && deal.amount().compareTo(value.amount()) == 0, "Bid is linked to a deal");
            }
        }
        return repository.saveBid(value);
    }
    public synchronized void deleteBid(Long id) {
        repository.getBid(id);
        for (Model.Deal child : repository.allDeals()) {
            if (child.winningBidId().equals(id)) deleteDeal(child.id());
        }
        repository.deleteBid(id);
    }

    public synchronized List<Model.Deal> allDeals() { return repository.allDeals(); }
    public synchronized Model.Deal getDeal(Long id) { return repository.getDeal(id); }
    public synchronized Model.Deal createDeal(Model.Deal data) {
        return saveDeal(new Model.Deal(repository.nextId(), data.lotId(), data.winningBidId(), data.amount(), data.transferStatus()));
    }
    public synchronized Model.Deal updateDeal(Long id, Model.Deal data) {
        Model.Deal old = repository.getDeal(id);
        return saveDeal(new Model.Deal(id, data.lotId() != null ? data.lotId() : old.lotId(), data.winningBidId() != null ? data.winningBidId() : old.winningBidId(), data.amount() != null ? data.amount() : old.amount(), data.transferStatus() != null ? data.transferStatus() : old.transferStatus()));
    }
    private Model.Deal saveDeal(Model.Deal value) {
        check(value.lotId() != null, "Required: lotId");
        check(value.winningBidId() != null, "Required: winningBidId");
        check(value.amount() != null, "Required: amount");
        check(value.transferStatus() != null && !value.transferStatus().isBlank(), "Required: transferStatus");
        repository.getLot(value.lotId());
        repository.getBid(value.winningBidId());
        check(value.amount().signum() > 0, "Amount must be positive");
        check(repository.getBid(value.winningBidId()).lotId().equals(value.lotId()), "Bid belongs to another lot");
        check(repository.getBid(value.winningBidId()).amount().compareTo(value.amount()) == 0, "Amount must match bid");
        return repository.saveDeal(value);
    }
    public synchronized void deleteDeal(Long id) {
        repository.getDeal(id);
        repository.deleteDeal(id);
    }
}
