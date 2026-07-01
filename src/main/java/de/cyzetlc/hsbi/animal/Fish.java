package de.cyzetlc.hsbi.animal;

public sealed interface Fish extends Animal permits Shark, Salmon {
}
