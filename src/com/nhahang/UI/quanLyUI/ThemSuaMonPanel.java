package com.nhahang.UI.quanLyUI;

import com.nhahang.doiTuong.MonAn;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.util.List;
import java.awt.event.MouseEvent;

public class ThemSuaMonPanel extends JPanel {

    private JButton btnQuayLai = new JButton("Quay Lại");
    private JButton btnThemSuaMon = new JButton("Thêm / Sửa Món");
    private JButton btnXoaMon = new JButton("Xóa Món");
    // Khai báo bảng
    private JTable bangMonAn;
    private DefaultTableModel modelBang;

    public ThemSuaMonPanel() {
        setLayout(null);
        setPreferredSize(new Dimension(700, 500));

        JLabel lblTieuDe = new JLabel("DANH SÁCH MÓN ĂN", SwingConstants.CENTER);
        lblTieuDe.setBounds(200, 10, 300, 30);
        lblTieuDe.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblTieuDe);

        btnQuayLai.setBounds(20, 20, 120, 30);
        btnQuayLai.setFocusPainted(false);
        btnQuayLai.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnQuayLai);

        btnThemSuaMon.setBounds(190, 60, 150, 35);
        btnThemSuaMon.setFocusPainted(false);
        btnThemSuaMon.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnThemSuaMon);

        btnXoaMon.setBounds(360, 60, 150, 35);
        btnXoaMon.setFocusPainted(false);
        btnXoaMon.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnXoaMon);
        // mảng chứa tên các cột
        String[] tenCacCot = {"Mã Món", "Tên Món", "Giá Tiền"};
        // đây là 1 class chứa thông tin về các cột trong bảng
        modelBang = new DefaultTableModel(tenCacCot, 0) {
            // phương thức này để khi nhấn click 2 lần vào 1 cột thì sẽ không cho phép chỉnh sửa
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        //đây là bảng chứa danh sách các món
        bangMonAn = new JTable(modelBang) {
            @Override
            // hàm này để thay đổi trạng thái được chọn của 1 dòng, toggle là khi ng dùng nhấn Ctrl, extend là ng dùng đang nhấn Shifft
            public void changeSelection(int rowIndex, int columnIndex, boolean toggle, boolean extend) {
                // nếu dòng được chọn mà không có đang nhấn Ctrl hay Shift thì chỉ cần nhấn chuột trái là dòng đó được bỏ chọn
                if (super.isRowSelected(rowIndex) && !toggle && !extend) {
                    super.clearSelection();
                } else {
                    super.changeSelection(rowIndex, columnIndex, toggle, extend);
                }
            }
        };
        bangMonAn.setRowHeight(25);
        bangMonAn.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        bangMonAn.setFont(new Font("Arial", Font.PLAIN, 14));

        bangMonAn.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int dongDuocClick = bangMonAn.rowAtPoint(e.getPoint());
                if (dongDuocClick == -1) {
                    bangMonAn.clearSelection();
                }
            }
        });

        JScrollPane thanhCuon = new JScrollPane(bangMonAn);
        thanhCuon.setBounds(50, 120, 600, 300);
        add(thanhCuon);
    }

    public void hienThiDanhSachRaBang(List<MonAn> danhSach) {
        modelBang.setRowCount(0);
        for (MonAn mon : danhSach) {
            Object[] row = {
                    mon.getMaMon(),
                    mon.getTenMon(),
                    mon.getGiaTien()
            };
            modelBang.addRow(row);
        }
    }

    public MonAn getMonAnDangChon() {
        int dongDuocChon = bangMonAn.getSelectedRow();
        if (dongDuocChon != -1) {
            try {
                String chuoiMa = modelBang.getValueAt(dongDuocChon, 0).toString();
                String ten = modelBang.getValueAt(dongDuocChon, 1).toString();
                String chuoiGia = modelBang.getValueAt(dongDuocChon, 2).toString();

                int ma = Integer.parseInt(chuoiMa);
                double gia = Double.parseDouble(chuoiGia);

                return new MonAn(ma, ten, gia);
            } catch (Exception e) {
                System.out.println( e.getMessage());
            }
        }
        return null;
    }

    public void addQuayLaiListener(ActionListener listener) {
        btnQuayLai.addActionListener(listener);
    }

    public void addThemSuaMonListener(ActionListener listener) {
        btnThemSuaMon.addActionListener(listener);
    }

    public void addBangMonAnMouseListener(MouseAdapter listener) {
        bangMonAn.addMouseListener(listener);
    }

    public void addXoaListener(ActionListener listener){
        btnXoaMon.addActionListener(listener);
    }
}