package com.nhahang.UI.nhanVienUI;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ChamCongPanel extends JPanel {
    // mảng chứa các ca làm việc để đẩy xuống db
    public final String[] danhSachCa = {
            "Ca Sáng (08:00 - 12:00)",
            "Ca Chiều (13:00 - 17:00)",
            "Ca Tối (17:00 - 22:00)"
    };
    public ArrayList<JButton> dsNutChamCong = new ArrayList<>();
    public JButton btnQuayLai;
    public ChamCongPanel() {
        setLayout(new BorderLayout());
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btnQuayLai = new JButton("Quay lại");
        btnQuayLai.setFont(new Font("Arial", Font.BOLD, 14));
        btnQuayLai.setBackground(new Color(220, 220, 220));
        btnQuayLai.setFocusPainted(false);
        btnQuayLai.setCursor(new Cursor(Cursor.HAND_CURSOR));
        leftPanel.add(btnQuayLai);
        // để chỉnh định dạng cho thời gian
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String homNay = LocalDate.now().format(formatter);
        JLabel lblTitle = new JLabel("CHẤM CÔNG NGÀY: " + homNay, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel rightEmptyPanel = new JPanel();
        rightEmptyPanel.setPreferredSize(btnQuayLai.getPreferredSize());

        headerPanel.add(leftPanel, BorderLayout.WEST);
        headerPanel.add(lblTitle, BorderLayout.CENTER);
        headerPanel.add(rightEmptyPanel, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 100, 100, 100));
        // dùng vòng lặp để hiển thị danh sách ca
        for (int i = 0; i < danhSachCa.length; i++) {
            JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 20));

            JLabel lblCa = new JLabel(danhSachCa[i]);
            lblCa.setFont(new Font("Arial", Font.BOLD, 16));
            lblCa.setPreferredSize(new Dimension(200, 30));

            JButton btn = new JButton("Chấm Công");
            btn.setPreferredSize(new Dimension(150, 40));
            btn.setFont(new Font("Arial", Font.BOLD, 14));

            dsNutChamCong.add(btn);
            row.add(lblCa);
            row.add(btn);
            centerPanel.add(row);
        }

        add(centerPanel, BorderLayout.CENTER);
    }
    // hàm này để cập nhật trạng thái nút chấm công
    public void capNhatTrangThaiNut(int viTriCa, boolean daChamCong) {
        JButton btn = dsNutChamCong.get(viTriCa);
        if (daChamCong) {
            btn.setText("Đã Chấm");
            btn.setBackground(Color.GRAY);
            btn.setForeground(Color.WHITE);
            btn.setEnabled(false);
        } else {
            btn.setText("Chấm Công");
            btn.setBackground(UIManager.getColor("Button.background"));
            btn.setForeground(Color.BLACK);
            btn.setEnabled(true);
        }
    }
}