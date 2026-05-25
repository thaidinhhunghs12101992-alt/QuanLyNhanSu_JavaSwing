package com.qlns.model;

public class Attendance {
    private String employeeId;
    private int month;
    private int year;
    private int workingDays;
    private int absentDays;
    private int overtimeHours;

    public Attendance(String employeeId, int month, int year, int workingDays, int absentDays, int overtimeHours) {
        this.employeeId = employeeId;
        this.month = month;
        this.year = year;
        this.workingDays = workingDays;
        this.absentDays = absentDays;
        this.overtimeHours = overtimeHours;
    }

    public String getEmployeeId() { return employeeId; }
    public int getMonth() { return month; }
    public int getYear() { return year; }
    public int getWorkingDays() { return workingDays; }
    public int getAbsentDays() { return absentDays; }
    public int getOvertimeHours() { return overtimeHours; }

    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    public void setMonth(int month) { this.month = month; }
    public void setYear(int year) { this.year = year; }
    public void setWorkingDays(int workingDays) { this.workingDays = workingDays; }
    public void setAbsentDays(int absentDays) { this.absentDays = absentDays; }
    public void setOvertimeHours(int overtimeHours) { this.overtimeHours = overtimeHours; }
}
