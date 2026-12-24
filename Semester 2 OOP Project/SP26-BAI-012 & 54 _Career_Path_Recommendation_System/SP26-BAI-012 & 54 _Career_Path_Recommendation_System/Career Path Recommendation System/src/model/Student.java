package model;

import interfaces.Saveable;
import java.util.ArrayList;

public class Student extends Person implements Saveable {
    public static final String DELIMITER = "|";

    private String educationLevel;
    private String degree;
    private final ArrayList<String> interests;
    private final ArrayList<String> skills;
    private ArrayList<RecommendationResult> recommendations;

    public Student() {
        super(); 
        this.educationLevel = "Undergraduate";
        this.degree = "Undecided";
        this.interests = new ArrayList<>();
        this.skills = new ArrayList<>();
        this.recommendations = new ArrayList<>();
    }

    public Student(String name, int age, String educationLevel, String degree) {
        super(name, age); 
        setEducationLevel(educationLevel);
        setDegree(degree);
        this.interests = new ArrayList<>();
        this.skills = new ArrayList<>();
        this.recommendations = new ArrayList<>();
    }

    public String getEducationLevel() {
        return educationLevel;
    }

    public void setEducationLevel(String educationLevel) {
        if (educationLevel == null || educationLevel.trim().isEmpty()) {
            throw new IllegalArgumentException("Education level cannot be empty.");
        }
        this.educationLevel = educationLevel.trim();
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        if (degree == null || degree.trim().isEmpty()) {
            throw new IllegalArgumentException("Degree or field of study cannot be empty.");
        }
        this.degree = degree.trim();
    }

    public ArrayList<String> getInterests() {
        return interests;
    }

    public void addInterest(String interest) {
        if (interest != null && !interest.trim().isEmpty() && !interests.contains(interest)) {
            interests.add(interest.trim());
        }
    }

    public ArrayList<String> getSkills() {
        return skills;
    }

    public void addSkill(String skill) {
        if (skill != null && !skill.trim().isEmpty() && !skills.contains(skill)) {
            skills.add(skill.trim());
        }
    }

    public ArrayList<RecommendationResult> getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(ArrayList<RecommendationResult> recommendations) {
        this.recommendations = recommendations;
    }

    @Override
    public String getSummary() {
        return getName() + " (Age " + getAge() + ") - " + educationLevel + " in " + degree;
    }

    
    @Override
    public String toFileString() {
        String interestList = interests.isEmpty() ? "None" : String.join(", ", interests);
        String skillList = skills.isEmpty() ? "None" : String.join(", ", skills);

        StringBuilder recText = new StringBuilder();
        if (recommendations.isEmpty()) {
            recText.append("No strong match");
        } else {
            for (int i = 0; i < recommendations.size(); i++) {
                recText.append(recommendations.get(i).toString());
                if (i < recommendations.size() - 1) {
                    recText.append(", ");
                }
            }
        }

        return getName() + DELIMITER
                + getAge() + DELIMITER
                + educationLevel + DELIMITER
                + degree + DELIMITER
                + interestList + DELIMITER
                + skillList + DELIMITER
                + recText.toString();
    }

    @Override
    public String toString() {
        return getSummary();
    }
}
