package com.qlns.model;

public class Position {
    private String id;
    private String name;
    private double salaryCoefficient;
    private double allowance;

    public Position(String id, String name, double salaryCoefficient, double allowance) {
        this.id = id;
        this.name = name;
        this.salaryCoefficient = salaryCoefficient;
        this.allowance = allowance;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getSalaryCoefficient() { return salaryCoefficient; }
    public double getAllowance() { return allowance; }

    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setSalaryCoefficient(double salaryCoefficient) { this.salaryCoefficient = salaryCoefficient; }
    public void setAllowance(double allowance) { this.allowance = allowance; }

    @Override
    public String toString() { return id + " - " + name; }
}
