package de.cyzetlc.hsbi.animal;

public record Sparrow(String name) implements Bird {

    @Override
    public String getName() {
        return name;
    }
}
