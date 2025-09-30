import java.util.*;

interface Subscriber {
    void update(String news);
}

class NewsPublisher {
    private final List<Subscriber> subs = new ArrayList<>();

    public void subscribe(Subscriber s) { subs.add(s); }
    public void unsubscribe(Subscriber s) { subs.remove(s); }
    public void publish(String news) {
        System.out.println("Publishing: " + news);
        for (Subscriber s : subs) s.update(news);
    }
}

class NewsSubscriber implements Subscriber {
    private final String name;
    public NewsSubscriber(String name) { this.name = name; }
    public void update(String news) {
        System.out.println(name + " received: " + news);
    }
}

public class ObserverExample {
    public static void main(String[] args) {
        NewsPublisher publisher = new NewsPublisher();
        Subscriber alice = new NewsSubscriber("Alice");
        Subscriber bob = new NewsSubscriber("Bob");

        publisher.subscribe(alice);
        publisher.subscribe(bob);

        publisher.publish("New article on Design Patterns!");
        publisher.unsubscribe(bob);
        publisher.publish("Second article released!");
    }
}
