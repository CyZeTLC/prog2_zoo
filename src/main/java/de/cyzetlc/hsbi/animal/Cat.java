package de.cyzetlc.hsbi.animal;

public record Cat(String name) implements Mammal {

    @Override
    public String getName() {
        return name;
    }
}
