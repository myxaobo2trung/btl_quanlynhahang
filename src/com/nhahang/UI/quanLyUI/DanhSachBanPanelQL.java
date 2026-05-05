package com.nhahang.UI.quanLyUI;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import com.nhahang.doiTuong.BanAn;
// panel để hiển thị danh sách bàn
public class DanhSachBanPanelQL extends JPanel {
    // mảng chứa danh sách bàn
    public ArrayList<JButton> dsNutBan = new ArrayList<>();
    public JButton btnQuayLai;
    private JPanel tablePanel;

    public DanhSachBanPanelQL() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btnQuayLai = new JButton("Quay lại");
        btnQuayLai.setFont(new Font("Arial", Font.BOLD, 14));
        btnQuayLai.setBackground(new Color(220, 220, 220));
        btnQuayLai.setFocusPainted(false);
        btnQuayLai.setCursor(new Cursor(Cursor.HAND_CURSOR));
        leftPanel.add(btnQuayLai);

        JLabel title = new JLabel("Danh sách bàn", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        headerPanel.add(leftPanel, BorderLayout.WEST);
        headerPanel.add(title, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);
        //để số hàng ban đầu là 0, sau khi đọc db thì sẽ cập nhật sau
        tablePanel = new JPanel(new GridLayout(0, 3, 30, 30));
        tablePanel.setBorder(BorderFactory.createEmptyBorder(20, 80, 50, 80)); // Ép lưới nhỏ lại cho đẹp
        add(tablePanel, BorderLayout.CENTER);
    }
    public void danhSachBan(List<BanAn> danhSach){
        //dòng này vẽ lại ds bàn, tránh trường hợp mở bàn này và đóng bàn khác khiến giao diện bị vẽ lại thêm 1 lần nữa
        tablePanel.removeAll();
        // vẽ lại danh sách các nút, tránh trường hợp mở bàn này và đóng bàn khác khiến giao diện bị vẽ lại
        dsNutBan.clear();

        for (BanAn ban : danhSach){
            JButton btn = new JButton(ban.getTenBan());
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.setFocusPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR)); // tăắt khung viền

            if (ban.isTrangThai() == 1) {
                btn.setBackground(new Color(255, 99, 71));
                btn.setForeground(Color.WHITE);
                btn.setText(ban.getTenBan() + " (Có khách)");
            } else {
                btn.setBackground(new Color(144, 238, 144));
                btn.setForeground(Color.BLACK);
                btn.setText(ban.getTenBan() + " (Đang trống)");
            }
            // mỗi khi chạy thì ds bàn sẽ được lưu vào trong ban data ở trong ram, tắt app thì data mất, nhưng mở ra thì hàm này chạy lại và data vẫn còn
            btn.putClientProperty("ban data", ban);
            dsNutBan.add(btn);
            tablePanel.add(btn);
        }
        tablePanel.revalidate();
        tablePanel.repaint();
    }

}