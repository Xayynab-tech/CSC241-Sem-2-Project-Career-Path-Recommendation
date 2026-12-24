package service;

import interfaces.Recommendable;
import java.util.ArrayList;
import java.util.Arrays;
import model.Career;
import model.RecommendationResult;
import model.Student;

public class RecommendationService implements Recommendable {
    public static final int INTEREST_POINTS = 2;
    public static final int SKILL_POINTS = 3;
    public static final int DEFAULT_MIN_SCORE = 4;

    private final ArrayList<Career> careers;

    public RecommendationService() {
        this.careers = new ArrayList<>();
        initializeCareers();
    }
    private void initializeCareers() {
        careers.add(new Career(
            "AI Engineer",
            "Designs and builds intelligent systems that learn from data and automate tasks.",
            new ArrayList<>(Arrays.asList("Artificial Intelligence", "Mathematics and Statistics", "Research and Innovation", "Working with Technology")),
            new ArrayList<>(Arrays.asList("Programming", "Mathematics", "Logical Thinking", "Analytical Thinking")),
            new ArrayList<>(Arrays.asList("Python Programming", "Linear Algebra & Probability", "Machine Learning Basics")),
            new ArrayList<>(Arrays.asList("Intro to Python", "Basic Statistics", "What is Machine Learning?", "Simple Classification Models"))
        ));

        careers.add(new Career(
            "Data Scientist",
            "Analyzes large datasets to uncover patterns, build predictions, and guide decisions.",
            new ArrayList<>(Arrays.asList("Data Analysis", "Mathematics and Statistics", "Research and Innovation", "Artificial Intelligence")),
            new ArrayList<>(Arrays.asList("Mathematics", "Statistics", "Programming", "Analytical Thinking")),
            new ArrayList<>(Arrays.asList("Data Cleaning", "Statistical Modeling", "Data Visualization")),
            new ArrayList<>(Arrays.asList("Python with Pandas", "Descriptive Statistics", "Charts & Graphs", "SQL Basics"))
        ));

        careers.add(new Career(
            "Software Developer",
            "Builds, tests, and maintains desktop, mobile, and enterprise software applications.",
            new ArrayList<>(Arrays.asList("Software Development", "Problem Solving", "Working with Technology")),
            new ArrayList<>(Arrays.asList("Programming", "Logical Thinking", "Problem Solving", "Database Knowledge")),
            new ArrayList<>(Arrays.asList("Object-Oriented Programming", "Data Structures", "Version Control (Git)")),
            new ArrayList<>(Arrays.asList("Java / C++ Fundamentals", "OOP Principles", "Debugging Techniques", "GitHub Basics"))
        ));

        careers.add(new Career(
            "Web Developer",
            "Creates and maintains interactive websites and web-based applications.",
            new ArrayList<>(Arrays.asList("Web Development", "Designing and Creativity", "Software Development", "Working with Technology")),
            new ArrayList<>(Arrays.asList("Web Development", "Programming", "Creativity", "Database Knowledge")),
            new ArrayList<>(Arrays.asList("HTML & CSS", "JavaScript", "Responsive Design")),
            new ArrayList<>(Arrays.asList("Building Your First Webpage", "CSS Flexbox & Grid", "Basic JavaScript", "Simple Portfolio Site"))
        ));

        careers.add(new Career(
            "Data Analyst",
            "Interprets data using charts and reports to help organizations make smarter choices.",
            new ArrayList<>(Arrays.asList("Data Analysis", "Mathematics and Statistics", "Problem Solving")),
            new ArrayList<>(Arrays.asList("Analytical Thinking", "Mathematics", "Statistics", "Database Knowledge", "Communication")),
            new ArrayList<>(Arrays.asList("Microsoft Excel / Google Sheets", "SQL Queries", "Dashboard Building")),
            new ArrayList<>(Arrays.asList("Spreadsheets & Pivot Tables", "Basic SQL SELECT Queries", "Data Storytelling", "Power BI Basics"))
        ));

        careers.add(new Career(
            "Cybersecurity Analyst",
            "Protects computer systems, networks, and sensitive data from digital threats.",
            new ArrayList<>(Arrays.asList("Cybersecurity", "Problem Solving", "Working with Technology")),
            new ArrayList<>(Arrays.asList("Logical Thinking", "Problem Solving", "Programming", "Analytical Thinking")),
            new ArrayList<>(Arrays.asList("Computer Networks", "Operating Systems", "Security Fundamentals")),
            new ArrayList<>(Arrays.asList("How the Internet Works", "Password & Network Safety", "Linux Command Basics", "Common Cyber Threats"))
        ));

        careers.add(new Career(
            "UI/UX Designer",
            "Designs clean, easy-to-use, and visually appealing interfaces for apps and websites.",
            new ArrayList<>(Arrays.asList("Designing and Creativity", "Web Development", "Working with Technology")),
            new ArrayList<>(Arrays.asList("Creativity", "Communication", "Web Development", "Problem Solving")),
            new ArrayList<>(Arrays.asList("Wireframing", "Color & Typography", "User Research")),
            new ArrayList<>(Arrays.asList("Design Principles", "Intro to Figma / Canva", "Creating Simple Wireframes", "Usability Basics"))
        ));
    }

       @Override
    public ArrayList<RecommendationResult> recommend(Student student) {
        return recommend(student, DEFAULT_MIN_SCORE);
    }

       @Override
    public ArrayList<RecommendationResult> recommend(Student student, int minScore) {
        ArrayList<RecommendationResult> results = new ArrayList<>();

        for (Career career : careers) {
            RecommendationResult result = evaluateCareer(student, career);
            if (result.getScore() >= minScore) {
                results.add(result);
            }
        }

                for (int i = 0; i < results.size() - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < results.size(); j++) {
                if (results.get(j).getScore() > results.get(maxIndex).getScore()) {
                    maxIndex = j;
                }
            }
            if (maxIndex != i) {
                RecommendationResult temp = results.get(i);
                results.set(i, results.get(maxIndex));
                results.set(maxIndex, temp);
            }
        }

        return results;
    }

        private RecommendationResult evaluateCareer(Student student, Career career) {
        int score = 0;
        ArrayList<String> matchedInterests = new ArrayList<>();
        ArrayList<String> matchedSkills = new ArrayList<>();

        for (String interest : student.getInterests()) {
            if (career.getTargetInterests().contains(interest)) {
                score += INTEREST_POINTS;
                matchedInterests.add(interest);
            }
        }

        for (String skill : student.getSkills()) {
            if (career.getTargetSkills().contains(skill)) {
                score += SKILL_POINTS;
                matchedSkills.add(skill);
            }
        }

        return new RecommendationResult(career, score, matchedInterests, matchedSkills);
    }
}
