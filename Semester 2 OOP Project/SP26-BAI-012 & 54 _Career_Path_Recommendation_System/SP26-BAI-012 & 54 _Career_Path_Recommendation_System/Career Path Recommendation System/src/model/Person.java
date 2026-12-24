package model;

public abstract class Person {  
    private String name;
    private int age;

    public Person() {
        this.name = "Unknown";
        this.age = 18;
    }

    public Person(String name, int age) {
        setName(name);
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 16 || age > 60) {
            throw new IllegalArgumentException("Age must be between 16 and 60.");
        }
        this.age = age;
    }
    public abstract String getSummary();
}
