package com.qlns.ui;

import com.qlns.data.DataStore;
import com.qlns.model.UserAccount;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private final DataStore store;
    private final UserAccount user;

    public MainFrame(DataStore store, UserAccount user) {
        this.store = store;
        this.user = user;
        setTitle("Quản lý nhân sự - Xin chào " + user.getUsername() + " [" + user.getRole() + "]");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 680);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Nhân viên", new EmployeePanel(store));
        tabs.addTab("Phòng ban", new DepartmentPanel(store));
        tabs.addTab("Chức vụ", new PositionPanel(store));
        tabs.addTab("Chấm công", new AttendancePanel(store));
        tabs.addTab("Tính lương", new SalaryPanel(store));
        tabs.addTab("Thống kê", new ReportPanel(store));
        add(tabs, BorderLayout.CENTER);
    }
}
