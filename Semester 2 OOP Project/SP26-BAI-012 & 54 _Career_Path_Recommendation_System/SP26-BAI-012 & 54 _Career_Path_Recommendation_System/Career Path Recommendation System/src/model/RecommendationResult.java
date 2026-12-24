package model;

import java.util.ArrayList;

public class RecommendationResult {
    private final Career career; 
    private final int score;
    private final ArrayList<String> matchedInterests;
    private final ArrayList<String> matchedSkills;

    public RecommendationResult(
            Career career,
            int score,
            ArrayList<String> matchedInterests,
            ArrayList<String> matchedSkills) {
        this.career = career;
        this.score = score;
        this.matchedInterests = matchedInterests;
        this.matchedSkills = matchedSkills;
    }

    public Career getCareer() {
        return career;
    }

    public int getScore() {
        return score;
    }

    public ArrayList<String> getMatchedInterests() {
        return matchedInterests;
    }

    public ArrayList<String> getMatchedSkills() {
        return matchedSkills;
    }

    @Override
    public String toString() {
        return career.getTitle() + " (Score: " + score + ")";
    }
}
