package modelo;

import java.util.ArrayList;
import java.util.List;

public class Caretaker {
    private static final int MIN_STATES_FOR_UNDO = 0;
    private final List<Memento> mementos;

    public Caretaker() {
        this.mementos = new ArrayList<>();
    }

    public void addMemento(Memento memento) {
        this.mementos.add(memento.getMementoJugadasHechas()-1, memento);
        int index = memento.getMementoJugadasHechas();
        while(memento.getMementoJugadasHechas() < mementos.size()){
            this.mementos.remove(index);
            index++;
        }
    }

    public Memento getMemento(int index) {
        if (index < MIN_STATES_FOR_UNDO || index > (this.mementos.size()-1)) {
            System.out.println(index + " de " + this.mementos.size());
            throw new UnsupportedOperationException("No existe estado anterior para volver");
        }
        return this.mementos.get(index);
    }
}
