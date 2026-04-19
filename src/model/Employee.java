package model;

public class Employee extends Person {
    private int id;
    private String position;
    private double salary;
    private int score;

    public Employee(int id, String name, String email, String position, double salary, int score) {
        super(name, email);
        this.id = id;
        this.position = position;
        this.salary = salary;
        this.score = score;
    }

    public int getId() { return id; }
    public String getPosition() { return position; }
    public double getSalary() { return salary; }
    public int getScore() { return score; }
}
