package de.cyzetlc.hsbi.animal;

public record Lizard(String name) implements Reptile {

    @Override
    public String getName() {
        return name;
    }
}
