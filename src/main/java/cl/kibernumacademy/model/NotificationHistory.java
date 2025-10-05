package cl.kibernumacademy.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NotificationHistory {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public List<Notification> getNotifications() {
        return Collections.unmodifiableList(notifications);
    }

    // public List<Notification> getHistorial() {
    // return getNotifications();
    // }

}
