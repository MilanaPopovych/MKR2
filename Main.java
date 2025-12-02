package MKR2;

public class Main {
    public static void main(String[] args) {
        EventManager eventManager = EventManager.getInstance();

        EventManager anotherManager = EventManager.getInstance();
        System.out.println("\t\t **===== Перевірка роботи шаблону Singleton =====** ");
        System.out.println("\tОбидва менеджери однакові? " + (eventManager == anotherManager));

        AuthModule authModule = new AuthModule(eventManager);
        LoggingModule loggingModule = new LoggingModule(eventManager);
        new UserInterface(eventManager);

        System.out.println("\n\t\t *=== Сценарій 1: Успішна авторизація ===* \n");
        authModule.authorizeUser("User123");

        System.out.println("\n\t\t *=== Сценарій 2: Вихід користувача ===* \n");
        authModule.logoutUser("User123");

        System.out.println("\n\t\t *=== Сценарій 3: Незалежна подія ===* \n");
        eventManager.notifyObservers("access_denied", "IP 192.168.1.1");

        System.out.println("\n\t\t *=== Сценарій 4: Відписка та нова подія ===* \n");
        eventManager.unsubscribe(loggingModule);
        System.out.println(" *** Client: Подія 'user_authorized' після відписки LoggingModule.");
        authModule.authorizeUser("NewUser");
    }
}
