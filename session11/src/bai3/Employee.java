package bai3;

public abstract class Employee {
    private int id;
    private String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract double calculateSalary();

    public void showInfo() {
        System.out.println("ID: " + id);
        System.out.println("Tên: " + name);
    }
}
