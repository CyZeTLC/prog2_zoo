package de.cyzetlc.hsbi.animal;

public sealed interface Reptile extends Animal permits Snake, Lizard {
}
