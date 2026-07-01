package de.cyzetlc.hsbi.animal;

public sealed interface Mammal extends Animal permits Cat, Dog {
}
