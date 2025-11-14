package com.patrones.observer;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import com.patrones.model.Pizza;

public class DuplicationPublisher {

    private final List<DuplicationListener> listeners = new CopyOnWriteArrayList<>();

    public void addListener(DuplicationListener l) {
        listeners.add(l);
    }

    public void removeListener(DuplicationListener l) {
        listeners.remove(l);
    }

    public void notifyDuplicated(Pizza original, Pizza copy) {
        for (DuplicationListener l : listeners) {
            l.onIngredientsDuplicated(original, copy);
        }
    }
}
