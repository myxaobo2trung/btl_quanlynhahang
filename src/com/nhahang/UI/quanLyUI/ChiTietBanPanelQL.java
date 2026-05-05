package com.nhahang.UI.quanLyUI;

import com.nhahang.doiTuong.MonAn;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
// panel để hiển thị chi tiết mỗi bàn
public class ChiTietBanPanelQL extends JPanel {
    public JLabel lblTenBan;
    public JLabel lblSoNguoi;
    public JLabel lblTongTien;
    public JButton btnQuayLai;
    public JButton btnThanhToan;
    public JButton btnNhapSoNguoi;
    public JPanel panelDaChon;
    public JPanel panelMenu;
    // mảng chứa danh sách các món để thêm vào
    public ArrayList<JButton> dsNutMonAn = new ArrayList<>();

    public ChiTietBanPanelQL() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel topPanel = new JPanel(new BorderLayout());

        JPanel leftTopPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnQuayLai = new JButton("Quay lại");
        btnQuayLai.setFont(new Font("Arial", Font.BOLD, 14));
        btnQuayLai.setBackground(new Color(220, 220, 220));
        btnQuayLai.setFocusPainted(false);
        btnQuayLai.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnThanhToan = new JButton("Thanh toán");
        btnThanhToan.setFont(new Font("Arial", Font.BOLD, 14));
        btnThanhToan.setBackground(new Color(255, 99, 71));
        btnThanhToan.setForeground(Color.WHITE);
        btnThanhToan.setFocusPainted(false);
        btnThanhToan.setCursor(new Cursor(Cursor.HAND_CURSOR));

        leftTopPanel.add(btnQuayLai);
        leftTopPanel.add(btnThanhToan);

        lblTenBan = new JLabel("", SwingConstants.CENTER);
        lblTenBan.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel rightTopPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        lblSoNguoi = new JLabel("Số người: 0");
        lblSoNguoi.setFont(new Font("Arial", Font.ITALIC, 16));
        lblSoNguoi.setForeground(new Color(0, 102, 204));

        btnNhapSoNguoi = new JButton("Nhập");
        btnNhapSoNguoi.setFocusPainted(false);
        btnNhapSoNguoi.setCursor(new Cursor(Cursor.HAND_CURSOR));

        rightTopPanel.add(lblSoNguoi);
        rightTopPanel.add(btnNhapSoNguoi);

        topPanel.add(leftTopPanel, BorderLayout.WEST);
        topPanel.add(lblTenBan, BorderLayout.CENTER);
        topPanel.add(rightTopPanel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // panel chứa khung gọi món
        JPanel centerPanel = new JPanel(new BorderLayout());

        panelDaChon = new JPanel();
        panelDaChon.setLayout(new BoxLayout(panelDaChon, BoxLayout.Y_AXIS));
        panelDaChon.setBackground(Color.WHITE);

        JScrollPane scrollDaChon = new JScrollPane(panelDaChon);
        scrollDaChon.setBorder(BorderFactory.createTitledBorder("Các món đã gọi"));
        centerPanel.add(scrollDaChon, BorderLayout.CENTER);


        JPanel panelTinhTien = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JLabel lblTextTongCong = new JLabel("Tổng cộng: ");
        lblTextTongCong.setFont(new Font("Arial", Font.BOLD, 16));
        // tổng tiền ban đầu bằng 0
        lblTongTien = new JLabel("0");
        lblTongTien.setFont(new Font("Arial", Font.BOLD, 18));
        lblTongTien.setForeground(Color.RED);

        JLabel lblVND = new JLabel(" VNĐ");
        lblVND.setFont(new Font("Arial", Font.BOLD, 16));

        panelTinhTien.add(lblTextTongCong);
        panelTinhTien.add(lblTongTien);
        panelTinhTien.add(lblVND);

        centerPanel.add(panelTinhTien, BorderLayout.SOUTH);

        // thêm panel món và tổng tiền vào màn hình
        add(centerPanel, BorderLayout.CENTER);
        //Menu món có cột bằng 0 để đọc từ db, nếu dài hơn thì tự dãn ra
        panelMenu = new JPanel(new GridLayout(0, 4, 10, 10));
        panelMenu.setBackground(Color.WHITE);

        // cho menu và 1 Scroll Pane để có thể lướt được
        JScrollPane scrollMenu = new JScrollPane(panelMenu);
        scrollMenu.setBorder(BorderFactory.createTitledBorder("Danh sách món ăn"));
        scrollMenu.setPreferredSize(new Dimension(0, 200));

        add(scrollMenu, BorderLayout.SOUTH);
    }

    // hàm hiển thị danh sách món
    public void danhSachMonAn(List<MonAn> dsMon){
        panelMenu.removeAll();
        dsNutMonAn.clear();

        for(MonAn mon : dsMon){
            String textHienThi = "<html><center>" + mon.getTenMon() + "<br><font color='red'>" + mon.getGiaTien() + " đ</font></center></html>";
            JButton btnMon = new JButton(textHienThi);
            btnMon.setFont(new Font("Arial", Font.BOLD, 14));
            btnMon.setFocusPainted(false);
            btnMon.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Thêm con trỏ bàn tay cho đẹp
            //khi chạy đoạn này thì lấy data từ db cho vào đây và lưu vào ram
            btnMon.putClientProperty("mon an data", mon);
            dsNutMonAn.add(btnMon);
            panelMenu.add(btnMon);
        }
        // đoạn này để sắp xếp và vẽ lại giao diện sau khi lấy data từ db
        panelMenu.revalidate();
        panelMenu.repaint();
    }
    // hàm set tên bàn
    public void setTenBan(String tenBan) {
        lblTenBan.setText(tenBan);
    }
    // hàm set số người
    public void setSoNguoi(String soNguoi) {
        lblSoNguoi.setText("Số người: " + soNguoi);
    }
    // hàm thêm món ăn vào danh sách món đã gọi
    public void themMonVaoDanhSach(String tenMon) {
        JLabel lblMon = new JLabel("- " + tenMon);
        lblMon.setFont(new Font("Arial", Font.PLAIN, 16));
        lblMon.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        panelDaChon.add(lblMon);
        panelDaChon.revalidate();
        panelDaChon.repaint();
    }
    // hàm reset giao dện sau khi thanh toán xong
    public void resetGiaoDien(){
        lblTongTien.setText("0");
        panelDaChon.removeAll();
        panelDaChon.revalidate();
        panelDaChon.repaint();
    }
}