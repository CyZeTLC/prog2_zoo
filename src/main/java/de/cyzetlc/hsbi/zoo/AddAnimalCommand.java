package de.cyzetlc.hsbi.zoo;

import de.cyzetlc.hsbi.animal.Animal;

public class AddAnimalCommand<T extends Animal> implements Command<T> {

    private final T animal;
    private boolean executed;

    public AddAnimalCommand(T animal) {
        this.animal = animal;
    }

    @Override
    public Result<ZooError, String> execute(Enclosure<? super T> target) {
        if (!target.add(animal)) {
            return Result.failure(ZooError.ANIMAL_ALREADY_PRESENT);
        }
        executed = true;
        return Result.success(animal.getName() + " wurde zu " + target.getName() + " hinzugefügt");
    }

    @Override
    public Result<ZooError, String> undo(Enclosure<? super T> target) {
        if (!executed) {
            return Result.failure(ZooError.NOTHING_TO_UNDO);
        }
        if (!target.remove(animal)) {
            return Result.failure(ZooError.ANIMAL_NOT_FOUND);
        }
        executed = false;
        return Result.success(animal.getName() + " wurde wieder aus " + target.getName() + " entfernt");
    }

    @Override
    public String description() {
        return "Füge " + animal.getName() + " hinzu";
    }
}
