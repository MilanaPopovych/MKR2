package MKR2;

public class UserInterface implements IObserver {
    public UserInterface(EventManager manager) {
        manager.subscribe(this);
    }

    @Override
    public void update(String eventType, String data) {
        if ("user_authorized".equals(eventType)) {
            System.out.println(" *** UserInterface: Ласкаво просимо, " + data + "!");
        } else if ("user_logged_out".equals(eventType)) {
            System.out.println(" *** UserInterface: До побачення, " + data + "!");
        } else if ("access_denied".equals(eventType)) {
            System.out.println(" *** UserInterface: Помилка доступу!");
        }
    }
}
