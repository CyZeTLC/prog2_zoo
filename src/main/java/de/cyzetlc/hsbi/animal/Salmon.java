package de.cyzetlc.hsbi.animal;

public record Salmon(String name) implements Fish {

    @Override
    public String getName() {
        return name;
    }
}
