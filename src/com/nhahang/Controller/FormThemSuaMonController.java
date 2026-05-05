package com.nhahang.Controller;

import com.nhahang.UI.quanLyUI.FormThemSuaMonPanel;
import com.nhahang.DAO.MonAnDao;
import com.nhahang.doiTuong.MonAn;
import com.nhahang.utils.AppNavigator;

import javax.swing.JOptionPane;

public class FormThemSuaMonController {

    private FormThemSuaMonPanel view;
    private MonAnDao dao;
    private QuanLyMonController qlMonCtrl;
    // biến này để quản lý trạng thái nếu đang ở chế độ sửa nhân viên thì = true
    private boolean isEditMode;

    public FormThemSuaMonController(FormThemSuaMonPanel view, QuanLyMonController qlMonCtrl) {
        this.view = view;
        this.qlMonCtrl =qlMonCtrl;
        this.dao = new MonAnDao();
        this.isEditMode = false;
        initController();
    }

    public void themMon() {
        this.isEditMode = false;
        this.view.resetForm();
        this.view.setTrangThaiNhapMa(true);
    }
    public void suaMon(MonAn monCu) {
        this.isEditMode = true;
        this.view.setThongTinMon(
                monCu.getMaMon(),
                monCu.getTenMon(),
                monCu.getGiaTien()
        );
        this.view.setTrangThaiNhapMa(false);
    }

    private void initController() {

        this.view.addQuayLaiListener(e -> {
            AppNavigator.navigate("them sua mon screen");
        });
        this.view.addXacNhanListener(e -> {
            xuLyLuuMonVaoDatabase();
        });
    }

    private void xuLyLuuMonVaoDatabase() {
        String chuoiMa = view.getMaMon();
        String ten = view.getTenMon();
        String chuoiGia = view.getGiaTien();

        if (chuoiMa.isEmpty() || ten.isEmpty() || chuoiGia.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập đầy đủ thông tin!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int ma = 0;
        double gia = 0;
        try {
            ma = Integer.parseInt(chuoiMa);
            gia = Double.parseDouble(chuoiGia);

            if (ma <= 0 || gia <= 0) {
                JOptionPane.showMessageDialog(view, "Giá tiền phải lớn hơn 0!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Giá tiền phải là một con số hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        MonAn monDuocNhap = new MonAn(ma, ten, gia);

        boolean ketQua = false;

        if (isEditMode) {
            ketQua = dao.suaMon(monDuocNhap);
        } else {
            ketQua = dao.themMon(monDuocNhap);
        }


        if (ketQua) {
            String loiNhan = isEditMode ? "Cập nhật món thành công!" : "Đã thêm món mới thành công!";
            JOptionPane.showMessageDialog(view, loiNhan, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            if (qlMonCtrl != null) {
                qlMonCtrl.taiDuLieuLenBang();
            }
            if (!isEditMode) {
                view.resetForm();
            } else {
                AppNavigator.navigate("them sua mon screen");
            }

        } else {

            JOptionPane.showMessageDialog(view, "Thất bại! Vui lòng kiểm tra lại ", "Lỗi DB", JOptionPane.ERROR_MESSAGE);
        }
    }
}