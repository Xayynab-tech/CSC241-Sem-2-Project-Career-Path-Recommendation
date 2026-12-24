package model;

import java.util.ArrayList;

public class Career {
    private final String title;
    private final String description;
    private final ArrayList<String> targetInterests;
    private final ArrayList<String> targetSkills;
    private final ArrayList<String> skillsToLearn;
    private final ArrayList<String> learningTopics;

    public Career(
            String title,
            String description,
            ArrayList<String> targetInterests,
            ArrayList<String> targetSkills,
            ArrayList<String> skillsToLearn,
            ArrayList<String> learningTopics) {
        this.title = title;
        this.description = description;
        this.targetInterests = targetInterests;
        this.targetSkills = targetSkills;
        this.skillsToLearn = skillsToLearn;
        this.learningTopics = learningTopics;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public ArrayList<String> getTargetInterests() {
        return targetInterests;
    }

    public ArrayList<String> getTargetSkills() {
        return targetSkills;
    }

    public ArrayList<String> getSkillsToLearn() {
        return skillsToLearn;
    }

    public ArrayList<String> getLearningTopics() {
        return learningTopics;
    }
}
