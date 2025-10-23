import java.util.ArrayList;

public class Recommender {

    public static LearningModule recommend(User user, ArrayList<LearningModule> modules) {
        LearningModule bestModule = null;
        int minScore = Integer.MAX_VALUE;

        for (LearningModule module : modules) {
            int score = user.getScore(module.getTopic());
            if (score < minScore) {
                minScore = score;
                bestModule = module;
            }
        }

        return bestModule;
    }
}
