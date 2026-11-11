package EventSystem;

import java.util.LinkedList;
import java.util.List;

public abstract class Subjekt {
    private final List<Observer> observers = new LinkedList<>();
    public void attach(Observer observer) {
        this.observers.add(observer);
    }
    public void detach(Observer observer) {
        this.observers.remove(observer);
    }
    public void notifyObservers() {
        for (Observer observer : this.observers) observer.update();
    }
}
