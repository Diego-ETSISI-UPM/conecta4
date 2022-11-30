package es.upm.conecta4.modelo;

public interface Memorable {
    Memento createMemento();

    void restoreMemento(Memento memento);

}
