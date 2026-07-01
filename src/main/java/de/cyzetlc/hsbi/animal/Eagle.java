package de.cyzetlc.hsbi.animal;

public record Eagle(String name) implements Bird {

    @Override
    public String getName() {
        return name;
    }
}
