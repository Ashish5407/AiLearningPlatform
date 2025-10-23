import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample modules
        ArrayList<LearningModule> modules = new ArrayList<>();
        modules.add(new LearningModule("Java", "Learn Java basics"));
        modules.add(new LearningModule("Python", "Learn Python basics"));
        modules.add(new LearningModule("HTML/CSS", "Learn Web Development basics"));

        // Create user
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        User user = new User(name);

        // Enter scores
        for (LearningModule module : modules) {
            System.out.print("Enter your score in " + module.getTopic() + " (0-100): ");
            int score = sc.nextInt();
            user.setScore(module.getTopic(), score);
        }

        // Recommend module
        LearningModule recommended = Recommender.recommend(user, modules);
        System.out.println("\nHello " + user.getName() + ", we recommend you study: " + recommended.getTopic());
        System.out.println("Content: " + recommended.getContent());

        sc.close();
    }
}
