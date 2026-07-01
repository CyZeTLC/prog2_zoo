package de.cyzetlc.hsbi.animal;

public record Shark(String name) implements Fish {

    @Override
    public String getName() {
        return name;
    }
}
