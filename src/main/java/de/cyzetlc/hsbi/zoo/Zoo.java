package de.cyzetlc.hsbi.zoo;

import de.cyzetlc.hsbi.animal.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class Zoo {

    private static final Logger LOGGER = Logger.getLogger(Zoo.class.getName());

    private final List<Enclosure<? extends Animal>> enclosures = new ArrayList<>();

    public void addEnclosure(Enclosure<? extends Animal> enclosure) {
        LOGGER.info(() -> "addEnclosure aufgerufen mit enclosure=" + enclosure);

        if (enclosure == null) {
            LOGGER.severe("addEnclosure: übergebenes Gehege ist null - Aufruf wird ignoriert");
            return;
        }

        if (findEnclosureByNameInternal(enclosure.getName()).isPresent()) {
            LOGGER.severe(() -> "addEnclosure: Gehege-Name '" + enclosure.getName()
                    + "' ist bereits vergeben - Namenseindeutigkeit verletzt, Gehege wird NICHT hinzugefügt");
            return;
        }

        enclosures.add(enclosure);
        LOGGER.fine(() -> "addEnclosure erfolgreich - Zoo hat jetzt " + enclosures.size() + " Gehege");
    }

    public List<Enclosure<? extends Animal>> getEnclosures() {
        LOGGER.info("getEnclosures aufgerufen");
        List<Enclosure<? extends Animal>> result = new ArrayList<>(enclosures);
        LOGGER.fine(() -> "getEnclosures liefert " + result.size() + " Gehege zurück");
        return result;
    }

    public Optional<Enclosure<? extends Animal>> findEnclosureByName(String name) {
        LOGGER.info(() -> "findEnclosureByName aufgerufen mit name='" + name + "'");

        Optional<Enclosure<? extends Animal>> result = findEnclosureByNameInternal(name);

        if (result.isEmpty()) {
            LOGGER.warning(() -> "findEnclosureByName: kein Gehege mit dem Namen '" + name + "' gefunden");
        } else {
            LOGGER.fine(() -> "findEnclosureByName: Gehege '" + name + "' mit "
                    + result.get().size() + " Tieren gefunden");
        }

        return result;
    }

    private Optional<Enclosure<? extends Animal>> findEnclosureByNameInternal(String name) {
        return enclosures.stream()
                .filter(enclosure -> enclosure.getName().equals(name))
                .findFirst();
    }

    public Optional<Animal> findAnimalByName(String animalName) {
        LOGGER.info(() -> "findAnimalByName aufgerufen mit animalName='" + animalName + "'");

        Optional<Animal> result = enclosures.stream()
                .<Animal>flatMap(enclosure -> enclosure.findAnimalByName(animalName).stream())
                .findFirst();

        if (result.isEmpty()) {
            LOGGER.warning(() -> "findAnimalByName: kein Tier mit dem Namen '" + animalName + "' gefunden");
        } else {
            LOGGER.fine(() -> "findAnimalByName: Tier '" + animalName + "' gefunden");
        }

        return result;
    }

    public List<Animal> getAllAnimals() {
        LOGGER.info("getAllAnimals aufgerufen");

        List<Animal> result = enclosures.stream()
                .flatMap(enclosure -> enclosure.getInhabitants().stream())
                .collect(Collectors.toList());

        LOGGER.fine(() -> "getAllAnimals liefert " + result.size() + " Tiere zurück");
        return result;
    }

    public List<Mammal> getAllMammals() {
        LOGGER.info("getAllMammals aufgerufen");

        List<Mammal> result = getAllAnimals().stream()
                .filter(Mammal.class::isInstance)
                .map(Mammal.class::cast)
                .collect(Collectors.toList());

        LOGGER.fine(() -> "getAllMammals liefert " + result.size() + " Mammals zurück");
        return result;
    }

    public List<Animal> getAnimalsByPredicate(Predicate<Animal> predicate) {
        LOGGER.info(() -> "getAnimalsByPredicate aufgerufen mit predicate=" + predicate);

        List<Animal> result = getAllAnimals().stream()
                .filter(predicate)
                .collect(Collectors.toList());

        LOGGER.fine(() -> "getAnimalsByPredicate liefert " + result.size() + " passende Tiere zurück");
        return result;
    }

    public Map<Class<?>, Long> countAnimalsByType() {
        LOGGER.info("countAnimalsByType aufgerufen");

        Map<Class<?>, Long> result = getAllAnimals().stream()
                .collect(Collectors.groupingBy(animal -> (Class<?>) animal.getClass(), Collectors.counting()));

        LOGGER.fine(() -> "countAnimalsByType liefert Verteilung über " + result.size() + " Tiertypen zurück");
        return result;
    }

    public List<Enclosure<? extends Animal>> getOvercrowdedEnclosures(int maxAnimals) {
        LOGGER.info(() -> "getOvercrowdedEnclosures aufgerufen mit maxAnimals=" + maxAnimals);

        if (maxAnimals < 0) {
            LOGGER.severe(() -> "getOvercrowdedEnclosures: maxAnimals=" + maxAnimals
                    + " ist negativ - unsinniger Schwellwert, Ergebnis kann nicht sinnvoll interpretiert werden");
        }

        List<Enclosure<? extends Animal>> result = enclosures.stream()
                .filter(enclosure -> enclosure.size() > maxAnimals)
                .collect(Collectors.toList());

        LOGGER.fine(() -> "getOvercrowdedEnclosures liefert " + result.size() + " überfüllte Gehege zurück");
        return result;
    }

    public String summary() {
        LOGGER.info("summary aufgerufen");

        List<Animal> allAnimals = getAllAnimals();

        String breakdown = allAnimals.stream()
                .collect(Collectors.groupingBy(this::animalGroupName, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .map(entry -> entry.getValue() + " " + entry.getKey())
                .collect(Collectors.joining(", "));

        String result = "Zoo mit " + enclosures.size() + " Gehegen und " + allAnimals.size()
                + " Tieren: " + breakdown;

        LOGGER.fine(() -> "summary erzeugt: " + result);
        return result;
    }

    private String animalGroupName(Animal animal) {
        if (animal instanceof Mammal) {
            return "Mammals";
        } else if (animal instanceof Bird) {
            return "Birds";
        } else if (animal instanceof Fish) {
            return "Fish";
        } else if (animal instanceof Reptile) {
            return "Reptiles";
        }
        LOGGER.severe(() -> "animalGroupName: Tier '" + animal.getName()
                + "' gehört zu keiner bekannten Tiergruppe - Inkonsistenz in der Typhierarchie");
        return "Unknown";
    }
}
