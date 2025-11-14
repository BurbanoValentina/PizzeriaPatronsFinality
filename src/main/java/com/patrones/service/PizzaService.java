package com.patrones.service;

import com.patrones.model.Pizza;
import com.patrones.observer.DuplicationPublisher;

public class PizzaService {

    private final DuplicationPublisher publisher;

    public PizzaService(DuplicationPublisher publisher) {
        this.publisher = publisher;
    }

    public Pizza duplicateIngredients(Pizza original, String newName) {
        Pizza copy = original.copyPizza(newName);
        publisher.notifyDuplicated(original, copy);
        return copy;
    }
}
