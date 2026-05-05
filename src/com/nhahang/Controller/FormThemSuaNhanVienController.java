package com.nhahang.Controller;

import com.nhahang.UI.quanLyUI.FormThemSuaNhanVienPanel;
import com.nhahang.DAO.NhanVienDAO;
import com.nhahang.doiTuong.NhanVien;
import com.nhahang.utils.AppNavigator;

import javax.swing.JOptionPane;

public class FormThemSuaNhanVienController {

    private FormThemSuaNhanVienPanel view;
    private NhanVienDAO dao;
    private DanhSachNhanVienController dsNvCtrl;
    private boolean isEditMode;
    public FormThemSuaNhanVienController(FormThemSuaNhanVienPanel view, DanhSachNhanVienController dsNvCtrl) {
        this.view = view;
        this.dao = new NhanVienDAO();
        this.dsNvCtrl = dsNvCtrl;
        this.isEditMode = false;

        initController();
    }
    public void themNhanVien() {
        this.isEditMode = false;
        this.view.resetForm();
        this.view.setTrangThaiNhapMa(true);
    }

    public void suaNhanVien(NhanVien nvCu) {
        this.isEditMode = true;
        this.view.setThongTinNhanVien(
                nvCu.getMaNV(),
                nvCu.getTenNV(),
                nvCu.getVaiTro(),
                nvCu.getUserName(),
                nvCu.getPassword()
        );
        this.view.setTrangThaiNhapMa(false);
    }

    private void initController() {
        this.view.addQuayLaiListener(e -> {
            this.view.resetForm();
            AppNavigator.navigate("them sua nhan vien screen");
        });

        this.view.addXacNhanListener(e -> {
            xuLyLuuNhanVienVaoDatabase();
        });
    }

    private void xuLyLuuNhanVienVaoDatabase() {
        String chuoiMa = view.getMaNV();
        String ten = view.getTenNV();
        String chuoiVaiTro = view.getChucVu();
        String username = view.getUsername();
        String password = view.getPassword();
        if (chuoiMa.isEmpty() || ten.isEmpty() || chuoiVaiTro.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập đầy đủ thông tin và chọn chức vụ!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int ma = 0;
        int vaiTro = 0;

        try {
            ma = Integer.parseInt(chuoiMa);

            if (ma <= 0) {
                JOptionPane.showMessageDialog(view, "Mã nhân viên phải lớn hơn 0!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Mã nhân viên BẮT BUỘC phải là số!", "Lỗi sai định dạng", JOptionPane.ERROR_MESSAGE);
            return;
        }

        NhanVien nvDuocNhap = new NhanVien(ma, ten, vaiTro, username, password);

        boolean ketQua = false;
        if (isEditMode) {
            ketQua = dao.suaNhanVien(nvDuocNhap);
        } else {
            ketQua = dao.themNhanVien(nvDuocNhap);
        }

        if (ketQua) {
            String loiNhan = isEditMode ? "Cập nhật nhân viên thành công!" : "Đã thêm nhân viên mới thành công!";
            JOptionPane.showMessageDialog(view, loiNhan, "Thành công", JOptionPane.INFORMATION_MESSAGE);
            if(dsNvCtrl != null){
                dsNvCtrl.taiDuLieuLenBang();
                AppNavigator.navigate("them sua nhan vien screen");
            }
        } else {
            JOptionPane.showMessageDialog(view, "Thất bại! Vui lòng kiểm tra lại", "Lỗi DB", JOptionPane.ERROR_MESSAGE);
        }
    }
}