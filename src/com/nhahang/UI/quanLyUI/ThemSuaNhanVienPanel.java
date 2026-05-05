package com.nhahang.UI.quanLyUI;

import com.nhahang.doiTuong.NhanVien;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class ThemSuaNhanVienPanel extends JPanel {

    private JButton btnQuayLai;
    private JButton btnThemSua;
    private JButton btnXoa;

    private JTable bangNhanVien;
    private DefaultTableModel modelBang;

    public ThemSuaNhanVienPanel() {
        setPreferredSize(new Dimension(800, 500));
        setLayout(null);

        btnQuayLai = new JButton("Quay lại");
        btnQuayLai.setBounds(20, 20, 120, 30);
        btnQuayLai.setFont(new Font("Arial", Font.BOLD, 14));
        btnQuayLai.setFocusPainted(false);
        btnQuayLai.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnQuayLai);

        JLabel title = new JLabel("DANH SÁCH NHÂN VIÊN", SwingConstants.CENTER);
        title.setBounds(250, 10, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title);

        btnThemSua = new JButton("Thêm / Sửa");
        btnThemSua.setBounds(200, 60, 150, 35);
        btnThemSua.setFocusPainted(false);
        btnThemSua.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnThemSua);

        btnXoa = new JButton("Xóa Nhân Viên");
        btnXoa.setBounds(400, 60, 150, 35);
        btnXoa.setFocusPainted(false);
        btnXoa.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(btnXoa);

        String[] tenCacCot = {"Mã NV", "Tên Nhân Viên", "Vai Trò", "Username", "Password"};

        modelBang = new DefaultTableModel(tenCacCot, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bangNhanVien = new JTable(modelBang){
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
        bangNhanVien.setRowHeight(25);
        bangNhanVien.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        bangNhanVien.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane thanhCuon = new JScrollPane(bangNhanVien);
        thanhCuon.setBounds(50, 120, 700, 300);
        add(thanhCuon);
    }


    public void hienThiDanhSachRaBang(List<NhanVien> danhSach) {
        modelBang.setRowCount(0);

        for (NhanVien nv : danhSach) {
            String tenVaiTro = (nv.getVaiTro() == 1) ? "Quản lý" : "Nhân viên";


            Object[] row = {
                    nv.getMaNV(),
                    nv.getTenNV(),
                    tenVaiTro,
                    nv.getUserName(),
                    nv.getPassword()
            };
            modelBang.addRow(row);
        }
    }

    public NhanVien getNhanVienDangChon() {
        int dongDuocChon = bangNhanVien.getSelectedRow();
        if (dongDuocChon != -1) {
            try {
                // ĐÃ SỬA: Bóc tách dữ liệu theo đúng vị trí các cột mới
                String chuoiMa = modelBang.getValueAt(dongDuocChon, 0).toString();
                String ten = modelBang.getValueAt(dongDuocChon, 1).toString();
                String chuoiVaiTro = modelBang.getValueAt(dongDuocChon, 2).toString();
                String username = modelBang.getValueAt(dongDuocChon, 3).toString();
                String password = modelBang.getValueAt(dongDuocChon, 4).toString();

                int maNV = Integer.parseInt(chuoiMa);
                int vaiTro = chuoiVaiTro.equals("Quản lý") ? 1 : 0;

                return new NhanVien(maNV, ten, vaiTro, username, password);

            } catch (Exception e) {
                System.out.println( e.getMessage());
            }
        }
        return null;
    }

    public void addQuayLaiListener(ActionListener listener) {
        btnQuayLai.addActionListener(listener);
    }

    public void addThemSuaNhanVienListener(ActionListener listener) {
        btnThemSua.addActionListener(listener);
    }

    public void addXoaListener(ActionListener listener) {
        btnXoa.addActionListener(listener);
    }

}