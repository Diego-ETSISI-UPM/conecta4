package modelo;

public interface Memorable {
    Memento createMemento();

    void restoreMemento(Memento memento);

}
