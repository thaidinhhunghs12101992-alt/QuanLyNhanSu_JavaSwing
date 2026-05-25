package com.qlns.ui;

import com.qlns.data.DataStore;
import com.qlns.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.DecimalFormat;

public class SalaryPanel extends JPanel {
    private final DataStore store;
    private DefaultTableModel model;
    private JTable table;
    private JTextField txtMonth, txtYear;
    private final DecimalFormat df = new DecimalFormat("#,###");

    public SalaryPanel(DataStore store) {
        this.store = store;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initUI();
    }

    private void initUI() {
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtMonth = new JTextField("5", 5); txtYear = new JTextField("2026", 8);
        JButton btnCalculate = new JButton("Tính lương");
        JLabel note = new JLabel("Số tiền lớn hơn 10,000,000 đã được mở rộng cột để hiển thị đầy đủ.");
        top.add(new JLabel("Tháng:")); top.add(txtMonth); top.add(new JLabel("Năm:")); top.add(txtYear); top.add(btnCalculate); top.add(note);
        add(top, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"Mã NV", "Họ tên", "Lương cơ bản", "Hệ số", "Phụ cấp", "Ngày công", "Ngày nghỉ", "Tăng ca", "Tổng lương", "Ghi chú"}, 0);
        table = new JTable(model);
        table.setAutoCreateRowSorter(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.setRowHeight(24);
        setColumnWidth(0, 80);
        setColumnWidth(1, 170);
        setColumnWidth(2, 130);
        setColumnWidth(3, 70);
        setColumnWidth(4, 120);
        setColumnWidth(5, 90);
        setColumnWidth(6, 90);
        setColumnWidth(7, 80);
        setColumnWidth(8, 150);
        setColumnWidth(9, 180);
        add(new JScrollPane(table), BorderLayout.CENTER);
        btnCalculate.addActionListener(e -> calculate());
    }

    private void setColumnWidth(int index, int width) {
        table.getColumnModel().getColumn(index).setPreferredWidth(width);
        table.getColumnModel().getColumn(index).setMinWidth(width);
    }

    private void calculate() {
        model.setRowCount(0);
        try {
            int month = Integer.parseInt(txtMonth.getText().trim());
            int year = Integer.parseInt(txtYear.getText().trim());
            for (Employee e : store.getEmployees()) {
                Attendance a = store.findAttendance(e.getId(), month, year);
                Position p = store.findPosition(e.getPositionId());
                double coefficient = p == null ? 1 : p.getSalaryCoefficient();
                double allowance = p == null ? 0 : p.getAllowance();
                int workingDays = a == null ? 0 : a.getWorkingDays();
                int absentDays = a == null ? 0 : a.getAbsentDays();
                int overtimeHours = a == null ? 0 : a.getOvertimeHours();
                double total = a == null ? e.getBaseSalary() * coefficient + allowance : store.calculateSalary(e, a);
                String note = a == null ? "Chưa có dữ liệu chấm công tháng này" : "";
                model.addRow(new Object[]{e.getId(), e.getFullName(), df.format(e.getBaseSalary()), coefficient, df.format(allowance), workingDays, absentDays, overtimeHours, df.format(total), note});
            }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Tháng/năm không hợp lệ.", "Lỗi", JOptionPane.ERROR_MESSAGE); }
    }
}
