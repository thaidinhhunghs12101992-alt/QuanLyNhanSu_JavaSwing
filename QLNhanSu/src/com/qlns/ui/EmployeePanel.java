package com.qlns.ui;

import com.qlns.data.DataStore;
import com.qlns.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;

public class EmployeePanel extends JPanel {
    private final DataStore store;
    private DefaultTableModel model;
    private JTable table;
    private JTextField txtId, txtName, txtBirth, txtPhone, txtEmail, txtAddress, txtStart, txtSalary, txtSearch;
    private JComboBox<String> cbGender, cbDepartment, cbPosition, cbStatus;

    public EmployeePanel(DataStore store) {
        this.store = store;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        initUI();
        loadTable("");
    }

    private void initUI() {
        JPanel form = new JPanel(new GridLayout(6, 4, 8, 8));
        txtId = new JTextField(); txtName = new JTextField(); txtBirth = new JTextField("1999-01-01");
        cbGender = new JComboBox<>(new String[]{"Nam", "Nữ", "Khác"}); txtPhone = new JTextField(); txtEmail = new JTextField();
        txtAddress = new JTextField(); cbDepartment = new JComboBox<>(); cbPosition = new JComboBox<>(); txtStart = new JTextField("2026-01-01");
        cbStatus = new JComboBox<>(new String[]{"Đang làm", "Nghỉ việc", "Thử việc"}); txtSalary = new JTextField("7000000");
        txtSearch = new JTextField(18);

        reloadDepartmentCombo();
        reloadPositionCombo();
        cbDepartment.setEditable(true);
        cbPosition.setEditable(true);
        cbDepartment.setToolTipText("Có thể chọn phòng ban có sẵn hoặc tự nhập phòng ban mới, ví dụ: Phòng Marketing");
        cbPosition.setToolTipText("Có thể chọn chức vụ/công việc có sẵn hoặc tự nhập công việc mới, ví dụ: Nhân viên IT");

        form.add(new JLabel("Mã NV:")); form.add(txtId);
        form.add(new JLabel("Họ tên:")); form.add(txtName);
        form.add(new JLabel("Ngày sinh:")); form.add(txtBirth);
        form.add(new JLabel("Giới tính:")); form.add(cbGender);
        form.add(new JLabel("SĐT:")); form.add(txtPhone);
        form.add(new JLabel("Email:")); form.add(txtEmail);
        form.add(new JLabel("Địa chỉ:")); form.add(txtAddress);
        form.add(new JLabel("Phòng ban:")); form.add(cbDepartment);
        form.add(new JLabel("Công việc/Chức vụ:")); form.add(cbPosition);
        form.add(new JLabel("Ngày vào làm:")); form.add(txtStart);
        form.add(new JLabel("Trạng thái:")); form.add(cbStatus);
        form.add(new JLabel("Lương cơ bản:")); form.add(txtSalary);

        JPanel top = new JPanel(new BorderLayout(5, 5));
        top.add(form, BorderLayout.CENTER);

        JPanel action = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAdd = new JButton("Thêm"); JButton btnUpdate = new JButton("Sửa"); JButton btnDelete = new JButton("Xóa");
        JButton btnClear = new JButton("Làm mới"); JButton btnSearch = new JButton("Tìm");
        action.add(btnAdd); action.add(btnUpdate); action.add(btnDelete); action.add(btnClear);
        action.add(new JLabel("Tìm theo mã/tên:")); action.add(txtSearch); action.add(btnSearch);
        top.add(action, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"Mã", "Họ tên", "Ngày sinh", "Giới tính", "SĐT", "Email", "Phòng", "Công việc", "Ngày vào", "Trạng thái", "Lương CB"}, 0);
        table = new JTable(model);
        table.setAutoCreateRowSorter(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnAdd.addActionListener(e -> addEmployee());
        btnUpdate.addActionListener(e -> updateEmployee());
        btnDelete.addActionListener(e -> deleteEmployee());
        btnClear.addActionListener(e -> clearForm());
        btnSearch.addActionListener(e -> loadTable(txtSearch.getText().trim()));
        table.getSelectionModel().addListSelectionListener(e -> fillFormFromTable());
    }

    private void reloadDepartmentCombo() {
        cbDepartment.removeAllItems();
        for (Department d : store.getDepartments()) cbDepartment.addItem(d.toString());
    }

    private void reloadPositionCombo() {
        cbPosition.removeAllItems();
        for (Position p : store.getPositions()) cbPosition.addItem(p.toString());
    }

    private String getComboText(JComboBox<String> combo) {
        Object item = combo.getEditor().getItem();
        return item == null ? "" : item.toString().trim();
    }

    private String getNameByDepartmentId(String id) {
        Department d = store.findDepartment(id);
        return d == null ? id : d.toString();
    }

    private String getNameByPositionId(String id) {
        Position p = store.findPosition(id);
        return p == null ? id : p.toString();
    }

    private double parseMoney(String value) {
        String cleaned = value.trim().replace(",", "").replace(".", "");
        return Double.parseDouble(cleaned);
    }

    private Employee formToEmployee() throws IOException {
        if (txtId.getText().trim().isEmpty() || txtName.getText().trim().isEmpty()) throw new IllegalArgumentException("Mã và họ tên không được trống.");
        double salary;
        try { salary = parseMoney(txtSalary.getText()); } catch (Exception e) { throw new IllegalArgumentException("Lương phải là số. Ví dụ nhập 10000000 hoặc 10,000,000."); }

        Department department = store.addDepartmentIfMissing(getComboText(cbDepartment));
        Position position = store.addPositionIfMissing(getComboText(cbPosition));
        reloadDepartmentCombo();
        reloadPositionCombo();
        cbDepartment.setSelectedItem(department.toString());
        cbPosition.setSelectedItem(position.toString());

        return new Employee(txtId.getText().trim(), txtName.getText().trim(), txtBirth.getText().trim(), cbGender.getSelectedItem().toString(), txtPhone.getText().trim(), txtEmail.getText().trim(), txtAddress.getText().trim(), department.getId(), position.getId(), txtStart.getText().trim(), cbStatus.getSelectedItem().toString(), salary);
    }

    private void addEmployee() {
        try {
            Employee e = formToEmployee();
            if (store.findEmployee(e.getId()) != null) { showError("Mã nhân viên đã tồn tại."); return; }
            store.getEmployees().add(e); store.saveEmployees(); loadTable(""); clearForm();
            JOptionPane.showMessageDialog(this, "Thêm nhân viên thành công!");
        } catch (Exception ex) { showError(ex.getMessage()); }
    }

    private void updateEmployee() {
        try {
            Employee data = formToEmployee(); Employee e = store.findEmployee(data.getId());
            if (e == null) { showError("Không tìm thấy nhân viên để sửa."); return; }
            e.setFullName(data.getFullName()); e.setBirthDate(data.getBirthDate()); e.setGender(data.getGender());
            e.setPhone(data.getPhone()); e.setEmail(data.getEmail()); e.setAddress(data.getAddress());
            e.setDepartmentId(data.getDepartmentId()); e.setPositionId(data.getPositionId()); e.setStartDate(data.getStartDate());
            e.setStatus(data.getStatus()); e.setBaseSalary(data.getBaseSalary());
            store.saveEmployees(); loadTable(""); JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
        } catch (Exception ex) { showError(ex.getMessage()); }
    }

    private void deleteEmployee() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) { showError("Vui lòng chọn hoặc nhập mã nhân viên."); return; }
        int confirm = JOptionPane.showConfirmDialog(this, "Xóa nhân viên " + id + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            store.getEmployees().removeIf(e -> e.getId().equalsIgnoreCase(id));
            try { store.saveEmployees(); } catch (IOException ex) { showError(ex.getMessage()); }
            loadTable(""); clearForm();
        }
    }

    private void loadTable(String keyword) {
        model.setRowCount(0);
        String k = keyword.toLowerCase();
        for (Employee e : store.getEmployees()) {
            if (!k.isEmpty() && !e.getId().toLowerCase().contains(k) && !e.getFullName().toLowerCase().contains(k)) continue;
            model.addRow(new Object[]{e.getId(), e.getFullName(), e.getBirthDate(), e.getGender(), e.getPhone(), e.getEmail(), getNameByDepartmentId(e.getDepartmentId()), getNameByPositionId(e.getPositionId()), e.getStartDate(), e.getStatus(), String.format("%,.0f", e.getBaseSalary())});
        }
    }

    private void fillFormFromTable() {
        int row = table.getSelectedRow(); if (row < 0) return;
        row = table.convertRowIndexToModel(row);
        Employee e = store.findEmployee(model.getValueAt(row, 0).toString()); if (e == null) return;
        txtId.setText(e.getId()); txtName.setText(e.getFullName()); txtBirth.setText(e.getBirthDate()); cbGender.setSelectedItem(e.getGender());
        txtPhone.setText(e.getPhone()); txtEmail.setText(e.getEmail()); txtAddress.setText(e.getAddress()); cbDepartment.setSelectedItem(getNameByDepartmentId(e.getDepartmentId()));
        cbPosition.setSelectedItem(getNameByPositionId(e.getPositionId())); txtStart.setText(e.getStartDate()); cbStatus.setSelectedItem(e.getStatus()); txtSalary.setText(String.format("%,.0f", e.getBaseSalary()));
    }

    private void clearForm() {
        txtId.setText(""); txtName.setText(""); txtBirth.setText("1999-01-01"); txtPhone.setText(""); txtEmail.setText(""); txtAddress.setText(""); txtStart.setText("2026-01-01"); txtSalary.setText("7000000");
        if (cbDepartment.getItemCount() > 0) cbDepartment.setSelectedIndex(0);
        if (cbPosition.getItemCount() > 0) cbPosition.setSelectedIndex(0);
    }

    private void showError(String msg) { JOptionPane.showMessageDialog(this, msg, "Lỗi", JOptionPane.ERROR_MESSAGE); }
}
