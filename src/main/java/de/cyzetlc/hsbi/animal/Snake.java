package de.cyzetlc.hsbi.animal;

public record Snake(String name) implements Reptile {

    @Override
    public String getName() {
        return name;
    }
}
