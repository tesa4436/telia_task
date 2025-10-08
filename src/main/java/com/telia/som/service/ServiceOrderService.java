package com.telia.som.service;

import com.telia.som.model.ServiceOrder;
import com.telia.som.repository.InMemoryServiceOrderRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class ServiceOrderService {
    private final InMemoryServiceOrderRepository repo;

    public ServiceOrderService(InMemoryServiceOrderRepository repo) {
        this.repo = repo;
    }

    public void create(ServiceOrder order) {
        repo.save(order);
    }

    public ServiceOrder read(String id) {
        return repo.findById(id);
    }

    public Collection<ServiceOrder> list() {
        return repo.findAll();
    }

    public void update(ServiceOrder order) {
        repo.save(order);
    }

    public void delete(String id) {
        repo.delete(id);
    }

    public boolean exists(String id) {
        return repo.exists(id);
    }
}
