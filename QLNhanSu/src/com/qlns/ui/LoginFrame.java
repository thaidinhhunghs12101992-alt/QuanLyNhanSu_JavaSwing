package com.qlns.ui;

import com.qlns.data.DataStore;
import com.qlns.model.UserAccount;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final DataStore store;
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public LoginFrame(DataStore store) {
        this.store = store;
        setTitle("Đăng nhập - Quản lý nhân sự");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 260);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("HỆ THỐNG QUẢN LÝ NHÂN SỰ", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        main.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        form.add(new JLabel("Tên đăng nhập:"));
        txtUsername = new JTextField("admin");
        form.add(txtUsername);
        form.add(new JLabel("Mật khẩu:"));
        txtPassword = new JPasswordField("123456");
        form.add(txtPassword);
        main.add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnLogin = new JButton("Đăng nhập");
        JButton btnExit = new JButton("Thoát");
        buttons.add(btnLogin);
        buttons.add(btnExit);
        main.add(buttons, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> login());
        btnExit.addActionListener(e -> System.exit(0));
        getRootPane().setDefaultButton(btnLogin);
        add(main);
    }

    private void login() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        UserAccount user = store.login(username, password);
        if (user == null) {
            JOptionPane.showMessageDialog(this, "Sai tài khoản hoặc mật khẩu!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        new MainFrame(store, user).setVisible(true);
        dispose();
    }
}
