package subject;

import observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class SocialMediaPost implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private String notification = "";

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(notification);
        }
    }

    public void setNotification(String newNotification) {
        this.notification = newNotification;
        notifyObservers();
    }
}