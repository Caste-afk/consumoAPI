package org.example;

import java.util.List;

public record Pokemon(int id, String name, List<Types> types) {
    @Override
    public String toString() {
        return "Pokemon{" + "id=" + id + ", name=" + name + ", types=" + types + '}';
    }
}
