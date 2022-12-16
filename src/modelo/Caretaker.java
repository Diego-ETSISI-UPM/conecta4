package modelo;

import java.util.ArrayList;
import java.util.List;

public class Caretaker {
    private static final int MIN_STATES_FOR_UNDO = 2;
    private final List<Memento> mementos;

    public Caretaker() {
        this.mementos = new ArrayList<>();
    }

    public void addMemento(Memento memento) {
        this.mementos.add(memento);
    }

    public Memento subtractMemento() {
        if (this.mementos.size() < MIN_STATES_FOR_UNDO) {
            throw new UnsupportedOperationException("No existe estado anterior para volver");
        }
        this.mementos.remove(this.mementos.size() - 1);
        return this.mementos.get(this.mementos.size() - 1);
    }
}
