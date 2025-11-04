package observer;

public class AnalyticsDashboard implements Observer {
    private String notification;

    @Override
    public void update(String notification) {
        this.notification = notification;
        display();
    }

    private void display() {
        System.out.println("Analytics Dashboard: " + notification);
    }
}