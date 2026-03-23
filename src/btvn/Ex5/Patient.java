package btvn.Ex5;

public class Patient {
    private int id;
    private String code;
    private String name;
    private int age;
    private String department;
    private String disease;
    private int daysAdmitted;
    private double cost;

    public Patient(int id, String code, String name, int age, String department, String disease, int daysAdmitted, double cost) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.age = age;
        this.department = department;
        this.disease = disease;
        this.daysAdmitted = daysAdmitted;
        this.cost = cost;
    }

    public Patient() {
    }

    public int getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public String getDisease() {
        return disease;
    }

    public int getDaysAdmitted() {
        return daysAdmitted;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public void setDisease(String disease) {
        this.disease = disease;
    }
    public void setDaysAdmitted(int daysAdmitted) {
        this.daysAdmitted = daysAdmitted;
    }
}


