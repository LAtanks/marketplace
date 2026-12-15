package me.latanks.marketplace.catalog.domain;

import java.util.List;

public interface IEventRepository {
    List<Event> findAll();
}
