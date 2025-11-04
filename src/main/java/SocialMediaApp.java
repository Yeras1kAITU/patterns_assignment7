import observer.AnalyticsDashboard;
import observer.Observer;
import observer.UserNotification;
import subject.SocialMediaPost;

public class SocialMediaApp {
    public static void main(String[] args) {
        SocialMediaPost post = new SocialMediaPost();
        Observer userNotification = new UserNotification();
        Observer analyticsDashboard = new AnalyticsDashboard();

        post.addObserver(userNotification);
        post.addObserver(analyticsDashboard);

        post.setNotification("Your post got a like!");
        post.setNotification("Your post was reposted!");
        post.setNotification("Your post got 5 new likes!");

        post.removeObserver(analyticsDashboard);
        post.setNotification("Someone reposted your post!");
    }
}