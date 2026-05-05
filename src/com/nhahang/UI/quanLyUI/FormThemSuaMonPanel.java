package com.nhahang.UI.quanLyUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
// form thêm sửa món
public class FormThemSuaMonPanel extends JPanel {
    private JTextField txtMa;
    private JTextField txtTen;
    private JTextField txtGia;
    private JButton btnXacNhan;
    private JButton btnQuayLai;

    public FormThemSuaMonPanel() {

        setPreferredSize(new Dimension(700, 400));
        setLayout(null);

        btnQuayLai = new JButton("Quay lại");
        btnQuayLai.setBounds(20, 20, 120, 30);
        btnQuayLai.setFont(new Font("Arial", Font.BOLD, 14));
        btnQuayLai.setFocusPainted(false);
        btnQuayLai.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnQuayLai);

        JLabel lblTitle = new JLabel("Thêm/Sửa Món", SwingConstants.CENTER);
        lblTitle.setBounds(250, 10, 250, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblTitle);

        JLabel lblMa = new JLabel("Mã Món");
        lblMa.setBounds(80, 70, 100, 30);
        lblMa.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblMa);

        txtMa = new JTextField();
        txtMa.setBounds(180, 65, 400, 40);
        txtMa.setFont(new Font("Arial", Font.PLAIN, 16));
        add(txtMa);

        JLabel lblTen = new JLabel("Tên Món");
        lblTen.setBounds(80, 130, 100, 30);
        lblTen.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblTen);

        txtTen = new JTextField();
        txtTen.setBounds(180, 125, 400, 40);
        txtTen.setFont(new Font("Arial", Font.PLAIN, 16));
        add(txtTen);

        JLabel lblGia = new JLabel("Giá tiền");
        lblGia.setBounds(80, 190, 100, 30);
        lblGia.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblGia);

        txtGia = new JTextField();
        txtGia.setBounds(180, 185, 400, 40);
        txtGia.setFont(new Font("Arial", Font.PLAIN, 16));
        add(txtGia);

        btnXacNhan = new JButton("Xác nhận");
        btnXacNhan.setBounds(260, 260, 150, 50);
        btnXacNhan.setFont(new Font("Arial", Font.BOLD, 16));
        btnXacNhan.setFocusPainted(false);
        btnXacNhan.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnXacNhan);

    }

    public String getMaMon() {
        return txtMa.getText().trim();
    }

    public String getTenMon() {
        return txtTen.getText().trim();
    }

    public String getGiaTien() {
        return txtGia.getText().trim();
    }
    // hàm này dùng để set thông tin cho khi muốn sửa món
    public void setThongTinMon(int ma, String ten, double gia) {
        txtMa.setText(String.valueOf(ma));
        txtTen.setText(ten);
        txtGia.setText(String.valueOf(gia));
        txtMa.setEditable(false);
    }

    // hàm này để reset lại form khi thêm/ sửa thành công
    public void resetForm() {
        txtMa.setText("");
        txtTen.setText("");
        txtGia.setText("");
        txtMa.setEditable(true);
        txtMa.requestFocus();
    }

    // sự kiện quay lại
    public void addQuayLaiListener(ActionListener listener) {
        btnQuayLai.addActionListener(listener);
    }
    public void addXacNhanListener(ActionListener listener) {
        btnXacNhan.addActionListener(listener);
    }
    // trạng thái của mã món, nếu mà click sửa thì mã món sẽ có trang thái là false
    public void setTrangThaiNhapMa(boolean duocNhap) {
        txtMa.setEditable(duocNhap);
    }

}