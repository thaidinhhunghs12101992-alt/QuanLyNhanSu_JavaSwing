package com.qlns.data;

import com.qlns.model.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class DataStore {
    private final Path dataDir;
    private final Path employeesFile;
    private final Path departmentsFile;
    private final Path positionsFile;
    private final Path attendanceFile;
    private final Path usersFile;

    private final List<Employee> employees = new ArrayList<>();
    private final List<Department> departments = new ArrayList<>();
    private final List<Position> positions = new ArrayList<>();
    private final List<Attendance> attendances = new ArrayList<>();
    private final List<UserAccount> users = new ArrayList<>();

    public DataStore() {
        dataDir = Paths.get("data");
        employeesFile = dataDir.resolve("employees.csv");
        departmentsFile = dataDir.resolve("departments.csv");
        positionsFile = dataDir.resolve("positions.csv");
        attendanceFile = dataDir.resolve("attendance.csv");
        usersFile = dataDir.resolve("users.csv");
    }

    public void loadAll() {
        try {
            Files.createDirectories(dataDir);
            createSampleFilesIfMissing();
            loadDepartments();
            loadPositions();
            loadEmployees();
            loadAttendance();
            loadUsers();
        } catch (IOException ex) {
            throw new RuntimeException("Không thể tải dữ liệu: " + ex.getMessage(), ex);
        }
    }

    private void createSampleFilesIfMissing() throws IOException {
        if (!Files.exists(departmentsFile)) {
            Files.write(departmentsFile, Arrays.asList(
                "PB01,Phòng Nhân sự,Quản lý nhân sự và tuyển dụng",
                "PB02,Phòng Kế toán,Quản lý tài chính và lương",
                "PB03,Phòng Kỹ thuật,Phát triển và vận hành hệ thống",
                "PB04,Phòng Kinh doanh,Phụ trách bán hàng"
            ), StandardCharsets.UTF_8);
        }
        if (!Files.exists(positionsFile)) {
            Files.write(positionsFile, Arrays.asList(
                "CV01,Giám đốc,5.0,5000000",
                "CV02,Trưởng phòng,3.5,3000000",
                "CV03,Nhân viên,2.5,1000000",
                "CV04,Thực tập sinh,1.2,500000"
            ), StandardCharsets.UTF_8);
        }
        if (!Files.exists(employeesFile)) {
            Files.write(employeesFile, Arrays.asList(
                "NV01,Nguyễn Văn An,1995-04-10,Nam,0901234567,an@example.com,TP.HCM,PB01,CV03,2022-01-05,Đang làm,7000000",
                "NV02,Trần Thị Bình,1997-08-20,Nữ,0912345678,binh@example.com,Bình Dương,PB02,CV03,2021-06-12,Đang làm,7500000",
                "NV03,Lê Minh Cường,1993-12-01,Nam,0988888888,cuong@example.com,Đồng Nai,PB03,CV02,2020-03-15,Đang làm,12000000"
            ), StandardCharsets.UTF_8);
        }
        if (!Files.exists(attendanceFile)) {
            Files.write(attendanceFile, Arrays.asList(
                "NV01,5,2026,24,2,8",
                "NV02,5,2026,25,1,4",
                "NV03,5,2026,26,0,10"
            ), StandardCharsets.UTF_8);
        }
        if (!Files.exists(usersFile)) {
            Files.write(usersFile, Arrays.asList(
                "admin,123456,ADMIN",
                "hr,123456,HR",
                "user,123456,EMPLOYEE"
            ), StandardCharsets.UTF_8);
        }
    }

    private List<String[]> readCsv(Path file) throws IOException {
        List<String[]> rows = new ArrayList<>();
        for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
            if (line.trim().isEmpty()) continue;
            rows.add(line.split(",", -1));
        }
        return rows;
    }

    private void loadEmployees() throws IOException {
        employees.clear();
        for (String[] r : readCsv(employeesFile)) {
            if (r.length >= 12) {
                employees.add(new Employee(r[0], r[1], r[2], r[3], r[4], r[5], r[6], r[7], r[8], r[9], r[10], parseDouble(r[11])));
            }
        }
    }

    private void loadDepartments() throws IOException {
        departments.clear();
        for (String[] r : readCsv(departmentsFile)) {
            if (r.length >= 3) departments.add(new Department(r[0], r[1], r[2]));
        }
    }

    private void loadPositions() throws IOException {
        positions.clear();
        for (String[] r : readCsv(positionsFile)) {
            if (r.length >= 4) positions.add(new Position(r[0], r[1], parseDouble(r[2]), parseDouble(r[3])));
        }
    }

    private void loadAttendance() throws IOException {
        attendances.clear();
        for (String[] r : readCsv(attendanceFile)) {
            if (r.length >= 6) attendances.add(new Attendance(r[0], parseInt(r[1]), parseInt(r[2]), parseInt(r[3]), parseInt(r[4]), parseInt(r[5])));
        }
    }

    private void loadUsers() throws IOException {
        users.clear();
        for (String[] r : readCsv(usersFile)) {
            if (r.length >= 3) users.add(new UserAccount(r[0], r[1], r[2]));
        }
    }

    public void saveEmployees() throws IOException {
        List<String> lines = new ArrayList<>();
        for (Employee e : employees) {
            lines.add(String.join(",", e.getId(), e.getFullName(), e.getBirthDate(), e.getGender(), e.getPhone(), e.getEmail(), e.getAddress(), e.getDepartmentId(), e.getPositionId(), e.getStartDate(), e.getStatus(), String.valueOf(e.getBaseSalary())));
        }
        Files.write(employeesFile, lines, StandardCharsets.UTF_8);
    }

    public void saveAttendance() throws IOException {
        List<String> lines = new ArrayList<>();
        for (Attendance a : attendances) {
            lines.add(String.join(",", a.getEmployeeId(), String.valueOf(a.getMonth()), String.valueOf(a.getYear()), String.valueOf(a.getWorkingDays()), String.valueOf(a.getAbsentDays()), String.valueOf(a.getOvertimeHours())));
        }
        Files.write(attendanceFile, lines, StandardCharsets.UTF_8);
    }

    public void saveDepartments() throws IOException {
        List<String> lines = new ArrayList<>();
        for (Department d : departments) {
            lines.add(String.join(",", d.getId(), d.getName(), d.getDescription()));
        }
        Files.write(departmentsFile, lines, StandardCharsets.UTF_8);
    }

    public void savePositions() throws IOException {
        List<String> lines = new ArrayList<>();
        for (Position p : positions) {
            lines.add(String.join(",", p.getId(), p.getName(), String.valueOf(p.getSalaryCoefficient()), String.valueOf(p.getAllowance())));
        }
        Files.write(positionsFile, lines, StandardCharsets.UTF_8);
    }

    public Department findDepartmentByName(String name) {
        for (Department d : departments) if (d.getName().equalsIgnoreCase(name)) return d;
        return null;
    }

    public Position findPositionByName(String name) {
        for (Position p : positions) if (p.getName().equalsIgnoreCase(name)) return p;
        return null;
    }

    public Department addDepartmentIfMissing(String input) throws IOException {
        String value = input == null ? "" : input.trim();
        if (value.isEmpty()) throw new IllegalArgumentException("Phòng ban không được trống.");
        Department byId = findDepartment(value);
        if (byId != null) return byId;
        Department byName = findDepartmentByName(value);
        if (byName != null) return byName;
        String id = String.format("PB%02d", departments.size() + 1);
        while (findDepartment(id) != null) id = String.format("PB%02d", departments.size() + 2);
        Department d = new Department(id, value, "Tự thêm từ màn hình nhân viên");
        departments.add(d);
        saveDepartments();
        return d;
    }

    public Position addPositionIfMissing(String input) throws IOException {
        String value = input == null ? "" : input.trim();
        if (value.isEmpty()) throw new IllegalArgumentException("Công việc/Chức vụ không được trống.");
        Position byId = findPosition(value);
        if (byId != null) return byId;
        Position byName = findPositionByName(value);
        if (byName != null) return byName;
        String id = String.format("CV%02d", positions.size() + 1);
        while (findPosition(id) != null) id = String.format("CV%02d", positions.size() + 2);
        Position pos = new Position(id, value, 1.0, 0);
        positions.add(pos);
        savePositions();
        return pos;
    }

    public UserAccount login(String username, String password) {
        for (UserAccount u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) return u;
        }
        return null;
    }

    public List<Employee> getEmployees() { return employees; }
    public List<Department> getDepartments() { return departments; }
    public List<Position> getPositions() { return positions; }
    public List<Attendance> getAttendances() { return attendances; }

    public Employee findEmployee(String id) {
        for (Employee e : employees) if (e.getId().equalsIgnoreCase(id)) return e;
        return null;
    }

    public Department findDepartment(String id) {
        for (Department d : departments) if (d.getId().equalsIgnoreCase(id)) return d;
        return null;
    }

    public Position findPosition(String id) {
        for (Position p : positions) if (p.getId().equalsIgnoreCase(id)) return p;
        return null;
    }

    public Attendance findAttendance(String employeeId, int month, int year) {
        for (Attendance a : attendances) {
            if (a.getEmployeeId().equalsIgnoreCase(employeeId) && a.getMonth() == month && a.getYear() == year) return a;
        }
        return null;
    }

    public double calculateSalary(Employee e, Attendance a) {
        Position p = findPosition(e.getPositionId());
        double coefficient = p == null ? 1 : p.getSalaryCoefficient();
        double allowance = p == null ? 0 : p.getAllowance();
        double overtimePay = a.getOvertimeHours() * 50000;
        double absentDeduction = a.getAbsentDays() * 200000;
        return e.getBaseSalary() * coefficient + allowance + overtimePay - absentDeduction;
    }

    private double parseDouble(String s) {
        try { return Double.parseDouble(s.trim()); } catch (Exception e) { return 0; }
    }

    private int parseInt(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
    }
}
