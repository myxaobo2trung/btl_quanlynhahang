package com.nhahang.UI.quanLyUI;

import javax.swing.*;
import java.awt.*;
// giao diện phần thanh toán
public class ThanhToanPanelQL extends JPanel {

    public JLabel lblTenBan;
    public JLabel lblSoNguoi;
    public JPanel panelChiTietMon;
    public JLabel lblTongTien;
    public JButton btnXacNhan;
    public JButton btnQuayLai;
    public JTextArea txtHoaDon;
    public ThanhToanPanelQL() {

        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JPanel headerPanel = new JPanel(new BorderLayout());

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0)); // FlowLayout để nút không bị kéo giãn
        btnQuayLai = new JButton("Quay lại");
        btnQuayLai.setFont(new Font("Arial", Font.BOLD, 14));
        btnQuayLai.setBackground(new Color(220, 220, 220)); // Màu xám nhạt
        btnQuayLai.setFocusPainted(false);
        btnQuayLai.setCursor(new Cursor(Cursor.HAND_CURSOR));
        leftPanel.add(btnQuayLai);

        // panel ở chính giữa, sẽ hiển thị danh sách các món đã gọi và tổng tiền
        JPanel centerTitlePanel = new JPanel();
        // xếp các item theo chiêều dọc
        centerTitlePanel.setLayout(new BoxLayout(centerTitlePanel, BoxLayout.Y_AXIS));

        lblTenBan = new JLabel("", SwingConstants.CENTER);
        lblTenBan.setFont(new Font("Arial", Font.BOLD, 26));
        lblTenBan.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTitle = new JLabel("CHI TIẾT HÓA ĐƠN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitle.setForeground(Color.DARK_GRAY);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerTitlePanel.add(lblTenBan);
        centerTitlePanel.add(Box.createVerticalStrut(10));
        centerTitlePanel.add(lblTitle);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        lblSoNguoi = new JLabel("");
        lblSoNguoi.setFont(new Font("Arial", Font.ITALIC, 16));
        lblSoNguoi.setForeground(new Color(0, 102, 204)); // Tô màu xanh nhẹ cho nổi bật
        rightPanel.add(lblSoNguoi);

        headerPanel.add(leftPanel, BorderLayout.WEST);
        headerPanel.add(centerTitlePanel, BorderLayout.CENTER);
        headerPanel.add(rightPanel, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        txtHoaDon = new JTextArea(10, 30);
        txtHoaDon.setEditable(false);
        txtHoaDon.setFont(new Font("Monospaced", Font.PLAIN, 14));

        panelChiTietMon = new JPanel();
        // xếp các item món ăn theo chiều dọc
        panelChiTietMon.setLayout(new BoxLayout(panelChiTietMon, BoxLayout.Y_AXIS));
        panelChiTietMon.setBackground(Color.WHITE);

        JScrollPane scrollBill = new JScrollPane(txtHoaDon);
        scrollBill.setBorder(BorderFactory.createTitledBorder("Chi tiết món ăn"));
        add(scrollBill, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));

        JPanel panelTongTien = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        lblTongTien = new JLabel("Tổng tiền: 0 VNĐ");
        lblTongTien.setFont(new Font("Arial", Font.BOLD, 20));
        lblTongTien.setForeground(new Color(220, 20, 60));
        panelTongTien.add(lblTongTien);

        JPanel panelButton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnXacNhan = new JButton("Xác nhận đã thanh toán");
        btnXacNhan.setPreferredSize(new Dimension(280, 50));
        btnXacNhan.setFont(new Font("Arial", Font.BOLD, 16));
        btnXacNhan.setBackground(new Color(60, 179, 113));
        btnXacNhan.setForeground(Color.WHITE);
        btnXacNhan.setFocusPainted(false);
        btnXacNhan.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelButton.add(btnXacNhan);

        bottomPanel.add(panelTongTien);
        bottomPanel.add(panelButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }
    // hàm làm mới hóa đơn,dùng khi thanh toán xong
    public void lamMoiHoaDon() {
        panelChiTietMon.removeAll();
        panelChiTietMon.revalidate();
        panelChiTietMon.repaint();
    }

    // hàm set thông tin cho bàn muốn thanh toán
    public void setThongTinBan(String tenBan, String soNguoi) {
        lblTenBan.setText(tenBan);
        lblSoNguoi.setText("Số người: " + soNguoi);
    }
    // hàm thêm món vào hóa đơn
    public void themMonVaoHoaDon(String tenMon, String giaTien) {
        JLabel lblMon = new JLabel("- " + tenMon + " .................... " + giaTien + "đ");
        lblMon.setFont(new Font("Arial", Font.PLAIN, 16));
        lblMon.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        panelChiTietMon.add(lblMon);
        panelChiTietMon.revalidate();
        panelChiTietMon.repaint();
    }

    public void setTongTien(String tongTien) {
        lblTongTien.setText("Tổng tiền: " + tongTien + " VNĐ");
    }
}