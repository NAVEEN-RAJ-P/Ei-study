import java.util.*;
import java.util.logging.Logger;

public class AstronautScheduler {
    private static final Logger logger = Logger.getLogger(AstronautScheduler.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ScheduleManager manager = ScheduleManager.getInstance();

        // Register one astronaut as an observer
        AstronautObserver astronaut = new AstronautObserver("Neil Armstrong");
        manager.registerObserver(astronaut);

        boolean running = true;
        logger.info("Astronaut Daily Schedule Organizer Started");

        while (running) {
            System.out.println("\n====== Astronaut Schedule Menu ======");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. View Tasks");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter task type (exercise, research, maintenance): ");
                    String type = scanner.nextLine();

                    System.out.print("Enter task description: ");
                    String desc = scanner.nextLine();

                    Task task = TaskFactory.createTask(type, desc);
                    if (task != null) {
                        manager.addTask(task);
                        logger.info("Task added: " + desc);
                    } else {
                        System.out.println("Invalid task type.");
                    }
                    break;

                case "2":
                    System.out.print("Enter task ID to remove: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        manager.removeTask(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a number.");
                    }
                    break;

                case "3":
                    manager.viewTasks();
                    break;

                case "4":
                    running = false;
                    System.out.println("Exiting... Goodbye Astronaut!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}

abstract class Task {
    private static int counter = 0;
    private final int id;
    protected String description;

    public Task(String description) {
        this.id = ++counter;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return "[" + id + "] (" + getType() + ") " + description;
    }
}

class ExerciseTask extends Task {
    public ExerciseTask(String description) {
        super(description);
    }
    @Override
    public String getType() { return "Exercise"; }
}

class ResearchTask extends Task {
    public ResearchTask(String description) {
        super(description);
    }
    @Override
    public String getType() { return "Research"; }
}

class MaintenanceTask extends Task {
    public MaintenanceTask(String description) {
        super(description);
    }
    @Override
    public String getType() { return "Maintenance"; }
}

class TaskFactory {
    public static Task createTask(String type, String description) {
        if (type == null || description == null || description.isBlank()) {
            return null;
        }
        switch (type.toLowerCase()) {
            case "exercise": return new ExerciseTask(description);
            case "research": return new ResearchTask(description);
            case "maintenance": return new MaintenanceTask(description);
            default: return null;
        }
    }
}

class ScheduleManager {
    private static ScheduleManager instance;
    private final List<Task> tasks;
    private final List<Observer> observers;
    private static final Logger logger = Logger.getLogger(ScheduleManager.class.getName());

    private ScheduleManager() {
        tasks = new ArrayList<>();
        observers = new ArrayList<>();
    }

    public static synchronized ScheduleManager getInstance() {
        if (instance == null) {
            instance = new ScheduleManager();
        }
        return instance;
    }

    public void addTask(Task task) {
        if (task == null) {
            logger.warning("Attempted to add null task.");
            return;
        }
        tasks.add(task);
        notifyObservers("Task added: " + task);
    }

    public void removeTask(int taskId) {
        Task toRemove = tasks.stream().filter(t -> t.getId() == taskId).findFirst().orElse(null);
        if (toRemove != null) {
            tasks.remove(toRemove);
            notifyObservers("Task removed: " + toRemove);
        } else {
            System.out.println("Task not found.");
        }
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled.");
        } else {
            System.out.println("Current Tasks:");
            tasks.forEach(System.out::println);
        }
    }

    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    private void notifyObservers(String message) {
        for (Observer obs : observers) {
            obs.update(message);
        }
    }
}

interface Observer {
    void update(String message);
}

class AstronautObserver implements Observer {
    private final String name;

    public AstronautObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println("Astronaut " + name + " notified: " + message);
    }
}
