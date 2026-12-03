package org.example;

import java.util.Objects;

public class Packaging {
    private final String name;
    private final double weight;

    public Packaging(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Packaging other = (Packaging) obj;
        return Objects.equals(this.name, other.name) && Objects.equals(this.weight, other.weight);
    }

    @Override
    public int hashCode(){
        return Objects.hash(name, weight);
    }

    @Override
    public String toString() {
        return "Packaging {name = " + name + ", weight = " + weight + '}';
    }
}
