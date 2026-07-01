package de.cyzetlc.hsbi.animal;

public sealed interface Animal permits Mammal, Fish, Reptile, Bird {
    String getName();
}
