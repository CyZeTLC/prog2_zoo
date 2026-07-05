package de.cyzetlc.hsbi.zoo;

import de.cyzetlc.hsbi.animal.Animal;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Logger;

public class CommandManager<T extends Animal> {

    private static final Logger LOGGER = Logger.getLogger(CommandManager.class.getName());

    private final Deque<Command<T>> undoStack = new ArrayDeque<>();
    private final Deque<Command<T>> redoStack = new ArrayDeque<>();

    public void executeCommand(Command<T> command, Enclosure<? super T> target) {
        LOGGER.info(() -> "executeCommand aufgerufen: " + command.description());

        Result<ZooError, String> result = command.execute(target);

        switch (result) {
            case Result.Success<ZooError, String> success -> {
                LOGGER.info(success.value());
                undoStack.push(command);
                redoStack.clear();
            }
            case Result.Failure<ZooError, String> failure ->
                    LOGGER.warning(() -> "executeCommand fehlgeschlagen: " + failure.error());
        }

        LOGGER.fine(() -> "Zustand: " + target);
    }

    public void undo(Enclosure<? super T> target) {
        if (undoStack.isEmpty()) {
            LOGGER.warning("undo: kein Kommando zum Rückgängigmachen vorhanden");
            return;
        }

        Command<T> command = undoStack.pop();
        LOGGER.info(() -> "undo aufgerufen: " + command.description());

        Result<ZooError, String> result = command.undo(target);

        switch (result) {
            case Result.Success<ZooError, String> success -> {
                LOGGER.info(success.value());
                redoStack.push(command);
            }
            case Result.Failure<ZooError, String> failure -> {
                LOGGER.warning(() -> "undo fehlgeschlagen: " + failure.error());
                undoStack.push(command);
            }
        }

        LOGGER.fine(() -> "Zustand: " + target);
    }

    public void redo(Enclosure<? super T> target) {
        if (redoStack.isEmpty()) {
            LOGGER.warning("redo: kein Kommando zum Wiederholen vorhanden");
            return;
        }

        Command<T> command = redoStack.pop();
        LOGGER.info(() -> "redo aufgerufen: " + command.description());

        Result<ZooError, String> result = command.execute(target);

        switch (result) {
            case Result.Success<ZooError, String> success -> {
                LOGGER.info(success.value());
                undoStack.push(command);
            }
            case Result.Failure<ZooError, String> failure -> {
                LOGGER.warning(() -> "redo fehlgeschlagen: " + failure.error());
                redoStack.push(command);
            }
        }

        LOGGER.fine(() -> "Zustand: " + target);
    }
}
