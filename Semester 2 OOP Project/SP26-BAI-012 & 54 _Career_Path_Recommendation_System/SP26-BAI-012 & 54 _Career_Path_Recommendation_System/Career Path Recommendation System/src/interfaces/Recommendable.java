package interfaces;

import java.util.ArrayList;
import model.RecommendationResult;
import model.Student;

public interface Recommendable {
    ArrayList<RecommendationResult> recommend(Student student);
    ArrayList<RecommendationResult> recommend(Student student, int minScore);
}
