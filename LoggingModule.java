package MKR2;

public class LoggingModule implements IObserver {
    public LoggingModule(EventManager manager) {
        manager.subscribe(this);
    }

    @Override
    public void update(String eventType, String data) {
        System.out.println("\t ==> LoggingModule: Подія '" + eventType + "' для користувача: " + data);
    }


}
