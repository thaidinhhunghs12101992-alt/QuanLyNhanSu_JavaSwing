package com.qlns;

import com.qlns.data.DataStore;
import com.qlns.ui.LoginFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                DataStore store = new DataStore();
                store.loadAll();
                new LoginFrame(store).setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Lỗi khởi động", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
