package MKR2;

import java.util.List;
import java.util.ArrayList;

public class EventManager implements ISubject {
    private static EventManager instance;
    private static final List<IObserver> observers = new ArrayList<>();
    private EventManager() {}

    public static EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    @Override
    public void subscribe(IObserver observer) {
        observers.add(observer);
        System.out.println("\t ==> EventManager: " + observer.getClass().getSimpleName() + " підписано.");
    }

    @Override
    public void unsubscribe(IObserver observer) {
        observers.remove(observer);
        System.out.println("\t ==> EventManager: " + observer.getClass().getSimpleName() + " відписано.");
    }

    @Override
    public void notifyObservers(String eventType, String data) {
        System.out.println(" *** EVENT TRIGGERED: " + eventType + " ***");
        for (IObserver observer : observers) {
            observer.update(eventType, data);
        }
    }
}
