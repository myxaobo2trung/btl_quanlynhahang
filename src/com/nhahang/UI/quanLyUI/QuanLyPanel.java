package com.nhahang.UI.quanLyUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class QuanLyPanel extends JPanel {

    private JButton btnNhanVien;
    private JButton btnMon;
    private JButton btnBan;
    private JButton btnDangXuat;

    public QuanLyPanel() {

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(40, 60, 60, 60));

        JLabel lbltitle = new JLabel("Quản lý", SwingConstants.CENTER);
        lbltitle.setFont(new Font("Arial", Font.BOLD, 24));
        lbltitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));
        add(lbltitle, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(2, 2, 50, 50));
        btnNhanVien = new JButton("Thêm/Sửa Nhân Viên");
        btnMon = new JButton("Thêm/Sửa Món");
        btnBan = new JButton("Danh Sách Bàn");
        btnDangXuat = new JButton("Đăng xuất");

        Font btnFont = new Font("Arial", Font.PLAIN, 16);
        btnNhanVien.setFont(btnFont);
        btnMon.setFont(btnFont);
        btnBan.setFont(btnFont);
        btnDangXuat.setFont(btnFont);

        gridPanel.add(btnNhanVien);
        gridPanel.add(btnBan);
        gridPanel.add(btnMon);
        gridPanel.add(btnDangXuat);

        add(gridPanel, BorderLayout.CENTER);

    }


    public void addNhanVienListener(ActionListener listener) {
        btnNhanVien.addActionListener(listener);
    }

    public void addMonListener(ActionListener listener) {
        btnMon.addActionListener(listener);
    }

    public void addBanListener(ActionListener listener) {
        btnBan.addActionListener(listener);
    }

    public void addDangXuatListener(ActionListener listener) {
        btnDangXuat.addActionListener(listener);
    }
}