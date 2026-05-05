package com.nhahang.UI.nhanVienUI;
import com.nhahang.utils.Session;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;


public class NhanVienPanel extends JPanel {
    private JButton btnChamCong;
    private JButton btnDanhSachBan;
    private JButton btnDangXuat;

    public NhanVienPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        JLabel title = new JLabel("Xin chào, chúc ngày mới tốt lành" , SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 50));
        btnChamCong = new JButton("Chấm công");
        btnChamCong.setPreferredSize(new Dimension(300, 120));
        btnDanhSachBan = new JButton("Danh sách bàn");
        btnDanhSachBan.setPreferredSize(new Dimension(300, 120));
        centerPanel.add(btnChamCong);
        centerPanel.add(btnDanhSachBan);
        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnDangXuat = new JButton("Đăng xuất");
        btnDangXuat.setPreferredSize(new Dimension(240, 90));
        bottomPanel.add(btnDangXuat);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void addChamCongListener(ActionListener listener) {
        btnChamCong.addActionListener(listener);
    }

    public void addDanhSachBanListener(ActionListener listener) {
        btnDanhSachBan.addActionListener(listener);
    }

    public void addDangXuatListener(ActionListener listener) {
        btnDangXuat.addActionListener(listener);
    }
}