package com.telia.som.repository;

import com.telia.som.model.ServiceOrder;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryServiceOrderRepository {
    private final Map<String, ServiceOrder> store = new ConcurrentHashMap<>();

    public void save(ServiceOrder order) {
        store.put(order.getServiceId(), order);
    }

    public ServiceOrder findById(String id) {
        return store.get(id);
    }

    public Collection<ServiceOrder> findAll() {
        return store.values();
    }

    public void delete(String id) {
        store.remove(id);
    }

    public boolean exists(String id) {
        return store.containsKey(id);
    }
}
