package dev.skystone;

import java.time.LocalDate;

public class Worker {

    private int id;
    private String name;
    private String mothersName;
    private String city;
    private String address;
    private double salary;
    private double bonus;
    private LocalDate hireDate;
    private LocalDate birthDate;
    private String birthPlace;

    public Worker() {
    }

    public Worker(int id, String name, String mothersName, String city, String address,
                  double salary, double bonus, LocalDate hireDate,
                  LocalDate birthDate, String birthPlace) {
        this.id = id;
        this.name = name;
        this.mothersName = mothersName;
        this.city = city;
        this.address = address;
        this.salary = salary;
        this.bonus = bonus;
        this.hireDate = hireDate;
        this.birthDate = birthDate;
        this.birthPlace = birthPlace;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMothersName() {
        return mothersName;
    }

    public void setMothersName(String mothersName) {
        this.mothersName = mothersName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getBirthPlace() {
        return birthPlace;
    }

    public void setBirthPlace(String birthPlace) {
        this.birthPlace = birthPlace;
    }
}