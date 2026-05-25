package com.qlns.ui;

import com.qlns.data.DataStore;
import com.qlns.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class ReportPanel extends JPanel {
    public ReportPanel(DataStore store) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        int total = store.getEmployees().size();
        int active = 0;
        Map<String, Integer> byDept = new HashMap<>();
        for (Employee e : store.getEmployees()) {
            if ("Đang làm".equalsIgnoreCase(e.getStatus())) active++;
            byDept.put(e.getDepartmentId(), byDept.getOrDefault(e.getDepartmentId(), 0) + 1);
        }
        JLabel summary = new JLabel("Tổng nhân viên: " + total + " | Đang làm: " + active + " | Nghỉ/khác: " + (total - active));
        summary.setFont(new Font("Arial", Font.BOLD, 16));
        add(summary, BorderLayout.NORTH);
        DefaultTableModel model = new DefaultTableModel(new String[]{"Phòng ban", "Tên phòng", "Số nhân viên"}, 0);
        for (Department d : store.getDepartments()) model.addRow(new Object[]{d.getId(), d.getName(), byDept.getOrDefault(d.getId(), 0)});
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
    }
}
