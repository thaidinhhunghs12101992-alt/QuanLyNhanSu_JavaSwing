package com.qlns.ui;

import com.qlns.data.DataStore;
import com.qlns.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AttendancePanel extends JPanel {
    private final DataStore store;
    private DefaultTableModel model;
    private JComboBox<String> cbEmployee;
    private JTextField txtMonth, txtYear, txtWorking, txtAbsent, txtOvertime;

    public AttendancePanel(DataStore store) {
        this.store = store;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initUI();
        loadTable();
    }

    private void initUI() {
        JPanel form = new JPanel(new GridLayout(2, 6, 8, 8));
        cbEmployee = new JComboBox<>();
        for (Employee e : store.getEmployees()) cbEmployee.addItem(e.getId());
        txtMonth = new JTextField("5"); txtYear = new JTextField("2026"); txtWorking = new JTextField("26"); txtAbsent = new JTextField("0"); txtOvertime = new JTextField("0");
        form.add(new JLabel("Mã NV:")); form.add(new JLabel("Tháng:")); form.add(new JLabel("Năm:")); form.add(new JLabel("Ngày làm:")); form.add(new JLabel("Ngày nghỉ:")); form.add(new JLabel("Giờ tăng ca:"));
        form.add(cbEmployee); form.add(txtMonth); form.add(txtYear); form.add(txtWorking); form.add(txtAbsent); form.add(txtOvertime);

        JButton btnSave = new JButton("Lưu chấm công");
        JPanel top = new JPanel(new BorderLayout()); top.add(form, BorderLayout.CENTER); top.add(btnSave, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"Mã NV", "Tháng", "Năm", "Ngày làm", "Ngày nghỉ", "Giờ tăng ca"}, 0);
        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        btnSave.addActionListener(e -> saveAttendance());
    }

    private void saveAttendance() {
        try {
            String empId = cbEmployee.getSelectedItem().toString();
            int month = Integer.parseInt(txtMonth.getText().trim());
            int year = Integer.parseInt(txtYear.getText().trim());
            int working = Integer.parseInt(txtWorking.getText().trim());
            int absent = Integer.parseInt(txtAbsent.getText().trim());
            int overtime = Integer.parseInt(txtOvertime.getText().trim());
            Attendance old = store.findAttendance(empId, month, year);
            if (old == null) store.getAttendances().add(new Attendance(empId, month, year, working, absent, overtime));
            else { old.setWorkingDays(working); old.setAbsentDays(absent); old.setOvertimeHours(overtime); }
            store.saveAttendance(); loadTable();
            JOptionPane.showMessageDialog(this, "Lưu chấm công thành công!");
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Dữ liệu chấm công không hợp lệ.", "Lỗi", JOptionPane.ERROR_MESSAGE); }
    }

    private void loadTable() {
        model.setRowCount(0);
        for (Attendance a : store.getAttendances()) model.addRow(new Object[]{a.getEmployeeId(), a.getMonth(), a.getYear(), a.getWorkingDays(), a.getAbsentDays(), a.getOvertimeHours()});
    }
}
