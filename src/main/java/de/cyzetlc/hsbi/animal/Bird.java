package de.cyzetlc.hsbi.animal;

public sealed interface Bird extends Animal permits Eagle, Sparrow {
}
