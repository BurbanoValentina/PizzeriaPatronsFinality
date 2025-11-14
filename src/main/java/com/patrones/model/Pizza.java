package com.patrones.model;

import java.util.ArrayList;
import java.util.List;

public class Pizza implements Cloneable {

    private final String name;
    private final boolean withCerdo;
    private final boolean withJamon;
    private final boolean withPepperoni;
    private final boolean withTocineta;
    private final boolean withPollo;
    private final boolean withTomate;
    private final boolean withPimenton;
    private final boolean withMaiz;
    private final boolean withJalapeno;
    private final boolean withChampinon;
    private final boolean withPina;
    private final boolean withCebolla;
    private final boolean withOregano;
    private final boolean withCheddar;
    private final boolean withPepinillos;

    public Pizza(String name) {
        this.name = name;
        this.withCerdo = false;
        this.withJamon = false;
        this.withPepperoni = false;
        this.withTocineta = false;
        this.withPollo = false;
        this.withTomate = false;
        this.withPimenton = false;
        this.withMaiz = false;
        this.withJalapeno = false;
        this.withChampinon = false;
        this.withPina = false;
        this.withCebolla = false;
        this.withOregano = false;
        this.withCheddar = false;
        this.withPepinillos = false;
    }

    public Pizza(Builder builder) {
        this.name = builder.name;
        this.withCerdo = builder.withCerdo;
        this.withJamon = builder.withJamon;
        this.withPepperoni = builder.withPepperoni;
        this.withTocineta = builder.withTocineta;
        this.withPollo = builder.withPollo;
        this.withTomate = builder.withTomate;
        this.withPimenton = builder.withPimenton;
        this.withMaiz = builder.withMaiz;
        this.withJalapeno = builder.withJalapeno;
        this.withChampinon = builder.withChampinon;
        this.withPina = builder.withPina;
        this.withCebolla = builder.withCebolla;
        this.withOregano = builder.withOregano;
        this.withCheddar = builder.withCheddar;
        this.withPepinillos = builder.withPepinillos;
    }

    public String getName() {
        return name;
    }

    public boolean isEmpty() {
        return getSelectedIngredients().isEmpty();
    }

    public List<String> getSelectedIngredients() {
        List<String> selected = new ArrayList<>();
        if (withCerdo) {
            selected.add("Cerdo");
        }
        if (withJamon) {
            selected.add("Jamón");
        }
        if (withPepperoni) {
            selected.add("Pepperoni");
        }
        if (withTocineta) {
            selected.add("Tocineta");
        }
        if (withPollo) {
            selected.add("Pollo");
        }
        if (withTomate) {
            selected.add("Tomate");
        }
        if (withPimenton) {
            selected.add("Pimentón");
        }
        if (withMaiz) {
            selected.add("Maíz");
        }
        if (withJalapeno) {
            selected.add("Jalapeño");
        }
        if (withChampinon) {
            selected.add("Champiñón");
        }
        if (withPina) {
            selected.add("Piña");
        }
        if (withCebolla) {
            selected.add("Cebolla");
        }
        if (withOregano) {
            selected.add("Orégano");
        }
        if (withCheddar) {
            selected.add("Cheddar");
        }
        if (withPepinillos) {
            selected.add("Pepinillos");
        }
        return selected;
    }

    public boolean isWithCerdo() {
        return withCerdo;
    }

    public boolean isWithJamon() {
        return withJamon;
    }

    public boolean isWithPepperoni() {
        return withPepperoni;
    }

    public boolean isWithTocineta() {
        return withTocineta;
    }

    public boolean isWithPollo() {
        return withPollo;
    }

    public boolean isWithTomate() {
        return withTomate;
    }

    public boolean isWithPimenton() {
        return withPimenton;
    }

    public boolean isWithMaiz() {
        return withMaiz;
    }

    public boolean isWithJalapeno() {
        return withJalapeno;
    }

    public boolean isWithChampinon() {
        return withChampinon;
    }

    public boolean isWithPina() {
        return withPina;
    }

    public boolean isWithCebolla() {
        return withCebolla;
    }

    public boolean isWithOregano() {
        return withOregano;
    }

    public boolean isWithCheddar() {
        return withCheddar;
    }

    public boolean isWithPepinillos() {
        return withPepinillos;
    }

    

    public Pizza copyPizza(String newName) {
        if (isEmpty()) {
            return new Pizza(newName);
        }
        Pizza copy = new Pizza.Builder()
            .name(newName)
            .withCerdo(this.withCerdo)
            .withJamon(this.withJamon)
            .withPepperoni(this.withPepperoni)
            .withTocineta(this.withTocineta)
            .withPollo(this.withPollo)
            .withTomate(this.withTomate)
            .withPimenton(this.withPimenton)
            .withMaiz(this.withMaiz)
            .withJalapeno(this.withJalapeno)
            .withChampinon(this.withChampinon)
            .withPina(this.withPina)
            .withCebolla(this.withCebolla)
            .withOregano(this.withOregano)
            .withCheddar(this.withCheddar)
            .withPepinillos(this.withPepinillos)
            .build();
        return copy;
    }

    public Pizza deepCopyWithClonedIngredients(String newName) {
        return copyPizza(newName);
    }

    public static class Builder {
        private String name;
        private boolean withCerdo = false;
        private boolean withJamon = false;
        private boolean withPepperoni = false;
        private boolean withTocineta = false;
        private boolean withPollo = false;
        private boolean withTomate = false;
        private boolean withPimenton = false;
        private boolean withMaiz = false;
        private boolean withJalapeno = false;
        private boolean withChampinon = false;
        private boolean withPina = false;
        private boolean withCebolla = false;
        private boolean withOregano = false;
        private boolean withCheddar = false;
        private boolean withPepinillos = false;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder withCerdo(boolean withCerdo) {
            this.withCerdo = withCerdo;
            return this;
        }

        public Builder withJamon(boolean withJamon) {
            this.withJamon = withJamon;
            return this;
        }

        public Builder withPepperoni(boolean withPepperoni) {
            this.withPepperoni = withPepperoni;
            return this;
        }

        public Builder withTocineta(boolean withTocineta) {
            this.withTocineta = withTocineta;
            return this;
        }

        public Builder withPollo(boolean withPollo) {
            this.withPollo = withPollo;
            return this;
        }

        public Builder withTomate(boolean withTomate) {
            this.withTomate = withTomate;
            return this;
        }

        public Builder withPimenton(boolean withPimenton) {
            this.withPimenton = withPimenton;
            return this;
        }

        public Builder withMaiz(boolean withMaiz) {
            this.withMaiz = withMaiz;
            return this;
        }

        public Builder withJalapeno(boolean withJalapeno) {
            this.withJalapeno = withJalapeno;
            return this;
        }

        public Builder withChampinon(boolean withChampinon) {
            this.withChampinon = withChampinon;
            return this;
        }

        public Builder withPina(boolean withPina) {
            this.withPina = withPina;
            return this;
        }

        public Builder withCebolla(boolean withCebolla) {
            this.withCebolla = withCebolla;
            return this;
        }

        public Builder withOregano(boolean withOregano) {
            this.withOregano = withOregano;
            return this;
        }

        public Builder withCheddar(boolean withCheddar) {
            this.withCheddar = withCheddar;
            return this;
        }

        public Builder withPepinillos(boolean withPepinillos) {
            this.withPepinillos = withPepinillos;
            return this;
        }

        public Pizza build() {
            if (name == null || name.isBlank()) {
                throw new IllegalStateException("Se requiere el nombre de la pizza");
            }
            if (!withCerdo && !withJamon && !withPepperoni && !withTocineta &&
                !withPollo && !withTomate && !withPimenton && !withMaiz &&
                !withJalapeno && !withChampinon && !withPina && !withCebolla &&
                !withOregano && !withCheddar && !withPepinillos) {
                return new Pizza(name);
            }
            return new Pizza(this);
        }
    }
}