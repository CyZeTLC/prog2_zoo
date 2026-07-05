package de.cyzetlc.hsbi.zoo;

import de.cyzetlc.hsbi.animal.Animal;

public class RemoveAnimalCommand<T extends Animal> implements Command<T> {

    private final T animal;
    private boolean executed;

    public RemoveAnimalCommand(T animal) {
        this.animal = animal;
    }

    @Override
    public Result<ZooError, String> execute(Enclosure<? super T> target) {
        if (!target.remove(animal)) {
            return Result.failure(ZooError.ANIMAL_NOT_FOUND);
        }
        executed = true;
        return Result.success(animal.getName() + " wurde aus " + target.getName() + " entfernt");
    }

    @Override
    public Result<ZooError, String> undo(Enclosure<? super T> target) {
        if (!executed) {
            return Result.failure(ZooError.NOTHING_TO_UNDO);
        }
        if (!target.add(animal)) {
            return Result.failure(ZooError.ANIMAL_ALREADY_PRESENT);
        }
        executed = false;
        return Result.success(animal.getName() + " wurde wieder zu " + target.getName() + " hinzugefügt");
    }

    @Override
    public String description() {
        return "Entferne " + animal.getName();
    }
}
