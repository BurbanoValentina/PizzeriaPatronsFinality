package com.patrones.observer;

import com.patrones.model.Pizza;

public interface DuplicationListener {

    void onIngredientsDuplicated(Pizza original, Pizza copy);
}
