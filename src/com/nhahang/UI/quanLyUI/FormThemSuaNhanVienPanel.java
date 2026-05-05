package com.nhahang.UI.quanLyUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
// form để thêm/ sửa nhân viên
public class FormThemSuaNhanVienPanel extends JPanel {

    private JTextField txtMa;
    private JTextField txtTen;
    private JTextField txtUsername;
    private JPasswordField txtPassword;

    private JRadioButton rdQuanLy;
    private JRadioButton rdNhanVien;
    private ButtonGroup groupChucVu;

    private JButton btnXacNhan;
    private JButton btnQuayLai;

    public FormThemSuaNhanVienPanel() {
        setPreferredSize(new Dimension(700, 500));
        setLayout(null);

        btnQuayLai = new JButton("Quay lại");
        btnQuayLai.setBounds(20, 20, 120, 30);
        btnQuayLai.setFont(new Font("Arial", Font.BOLD, 14));
        btnQuayLai.setFocusPainted(false);
        btnQuayLai.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnQuayLai);

        JLabel lblTitle = new JLabel("Thêm/Sửa Nhân Viên", SwingConstants.CENTER);
        lblTitle.setBounds(200, 10, 300, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblTitle);

        JLabel lblMa = new JLabel("Mã Nhân Viên");
        lblMa.setBounds(50, 70, 120, 30);
        lblMa.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblMa);

        txtMa = new JTextField();
        txtMa.setBounds(180, 65, 400, 40);
        txtMa.setFont(new Font("Arial", Font.PLAIN, 16));
        add(txtMa);

        JLabel lblTen = new JLabel("Họ Tên");
        lblTen.setBounds(50, 130, 120, 30);
        lblTen.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblTen);

        txtTen = new JTextField();
        txtTen.setBounds(180, 125, 400, 40);
        txtTen.setFont(new Font("Arial", Font.PLAIN, 16));
        add(txtTen);

        JLabel lblUsername = new JLabel("Tài khoản");
        lblUsername.setBounds(50, 190, 120, 30);
        lblUsername.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(180, 185, 400, 40);
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 16));
        add(txtUsername);

        JLabel lblPassword = new JLabel("Mật khẩu");
        lblPassword.setBounds(50, 250, 120, 30);
        lblPassword.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(180, 245, 400, 40);
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 16));
        add(txtPassword);

        JLabel lblChucVu = new JLabel("Chọn chức vụ");
        lblChucVu.setBounds(50, 310, 120, 30);
        lblChucVu.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblChucVu);

        rdQuanLy = new JRadioButton("Quản lý");
        rdQuanLy.setBounds(180, 310, 100, 30);
        rdQuanLy.setFont(new Font("Arial", Font.PLAIN, 16));

        rdNhanVien = new JRadioButton("Nhân Viên");
        rdNhanVien.setBounds(300, 310, 120, 30);
        rdNhanVien.setFont(new Font("Arial", Font.PLAIN, 16));

        groupChucVu = new ButtonGroup();
        groupChucVu.add(rdQuanLy);
        groupChucVu.add(rdNhanVien);
        add(rdQuanLy);
        add(rdNhanVien);

        btnXacNhan = new JButton("Xác nhận");
        btnXacNhan.setBounds(275, 380, 150, 50);
        btnXacNhan.setFont(new Font("Arial", Font.BOLD, 16));
        btnXacNhan.setFocusPainted(false);
        btnXacNhan.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnXacNhan);
    }


    public String getMaNV() { return txtMa.getText().trim(); }
    public String getTenNV() { return txtTen.getText().trim(); }
    public String getUsername() { return txtUsername.getText().trim(); }
    public String getPassword() { return new String(txtPassword.getPassword()).trim(); }

    public String getChucVu() {
        if (rdQuanLy.isSelected()) return "Quản lý";
        if (rdNhanVien.isSelected()) return "Nhân viên";
        return "";
    }

    // hàm này để set thông tin nhân viên khi click vào sửa nhân viên
    public void setThongTinNhanVien(int ma, String ten, int chucVu, String username, String password) {
        txtMa.setText(String.valueOf(ma));
        txtTen.setText(ten);
        txtUsername.setText(username);
        txtPassword.setText(password);
        txtMa.setEditable(false);
        if (chucVu == 1) {
            rdQuanLy.setSelected(true);
        } else {
            rdNhanVien.setSelected(true);
        }
    }
    // reset form khi thêm thành công
    public void resetForm() {
        txtMa.setText("");
        txtTen.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtMa.setEditable(true);
        groupChucVu.clearSelection();
        txtMa.requestFocus();
    }

    public void setTrangThaiNhapMa(boolean duocNhap) {
        txtMa.setEditable(duocNhap);
    }

    public void addQuayLaiListener(ActionListener listener) {
        btnQuayLai.addActionListener(listener);
    }

    public void addXacNhanListener(ActionListener listener) {
        btnXacNhan.addActionListener(listener);
    }
}