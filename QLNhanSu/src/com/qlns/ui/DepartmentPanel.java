package com.qlns.ui;

import com.qlns.data.DataStore;
import com.qlns.model.Department;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DepartmentPanel extends JPanel {
    public DepartmentPanel(DataStore store) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel note = new JLabel("Danh sách phòng ban. Dữ liệu mẫu nằm trong file data/departments.csv");
        add(note, BorderLayout.NORTH);
        DefaultTableModel model = new DefaultTableModel(new String[]{"Mã phòng", "Tên phòng", "Mô tả"}, 0);
        for (Department d : store.getDepartments()) model.addRow(new Object[]{d.getId(), d.getName(), d.getDescription()});
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}
