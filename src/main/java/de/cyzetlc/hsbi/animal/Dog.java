package de.cyzetlc.hsbi.animal;

public record Dog(String name) implements Mammal {

    @Override
    public String getName() {
        return name;
    }
}
