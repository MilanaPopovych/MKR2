package MKR2;

public class AuthModule implements IObserver {
    private final EventManager manager;

    public AuthModule(EventManager manager) {
        this.manager = manager;
        this.manager.subscribe(this);
    }

    public void authorizeUser(String username) {
        System.out.println("\t ==> AuthModule: Користувач " + username + " успішно авторизований.");
        manager.notifyObservers("user_authorized", username);
    }

    public void logoutUser(String username) {
        System.out.println("\t ==> AuthModule: Користувач " + username + " вийшов.");
        manager.notifyObservers("user_logged_out", username);
    }

    @Override
    public void update(String eventType, String data) { }

}
