package com.qlns.ui;

import com.qlns.data.DataStore;
import com.qlns.model.Position;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PositionPanel extends JPanel {
    public PositionPanel(DataStore store) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel note = new JLabel("Danh sách chức vụ. Hệ số lương và phụ cấp dùng để tính lương.");
        add(note, BorderLayout.NORTH);
        DefaultTableModel model = new DefaultTableModel(new String[]{"Mã chức vụ", "Tên chức vụ", "Hệ số", "Phụ cấp"}, 0);
        for (Position p : store.getPositions()) model.addRow(new Object[]{p.getId(), p.getName(), p.getSalaryCoefficient(), p.getAllowance()});
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }
}
