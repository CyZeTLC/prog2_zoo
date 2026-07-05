package de.cyzetlc.hsbi.zoo;

import de.cyzetlc.hsbi.animal.Animal;

public interface Command<T extends Animal> {

    Result<ZooError, String> execute(Enclosure<? super T> target);

    Result<ZooError, String> undo(Enclosure<? super T> target);

    String description();
}
