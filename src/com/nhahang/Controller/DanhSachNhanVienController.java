package com.nhahang.Controller;


import com.nhahang.UI.quanLyUI.FormThemSuaNhanVienPanel;
import com.nhahang.UI.quanLyUI.ThemSuaNhanVienPanel;
import com.nhahang.DAO.NhanVienDAO; // Chú ý: Import đúng tên class DAO của bạn
import com.nhahang.doiTuong.NhanVien; // Chú ý: Import đúng tên class Model của bạn
import com.nhahang.utils.AppNavigator;
import javax.swing.*;
import java.util.List;

public class DanhSachNhanVienController {

    private ThemSuaNhanVienPanel view;
    private NhanVienDAO dao;
    private FormThemSuaNhanVienController formThemSuaNhanVienController;

    public DanhSachNhanVienController(ThemSuaNhanVienPanel view) {
        this.view = view;
        this.dao = new NhanVienDAO();
        taiDuLieuLenBang();
        initController();
    }

    public void setFormThemSuaNhanVienController(FormThemSuaNhanVienController formThemSuaNhanVienController) {
        this.formThemSuaNhanVienController = formThemSuaNhanVienController;
    }

    public void taiDuLieuLenBang() {
        List<NhanVien> danhSach = dao.layDanhSachNhanVien();
        view.hienThiDanhSachRaBang(danhSach);
    }

    private void initController() {
        this.view.addThemSuaNhanVienListener(e -> {
            NhanVien nvDuocChon = view.getNhanVienDangChon();

            if (nvDuocChon == null) {
                if (formThemSuaNhanVienController != null) {
                    formThemSuaNhanVienController.themNhanVien();
                }
            } else {
                if (formThemSuaNhanVienController != null) {
                    formThemSuaNhanVienController.suaNhanVien(nvDuocChon);
                }
            }
            AppNavigator.navigate("form them sua nhan vien screen");
        });

        this.view.addXoaListener(e -> {
            NhanVien nvDuocChon = view.getNhanVienDangChon();

            if (nvDuocChon == null) {
                JOptionPane.showMessageDialog(
                        null,
                        "Vui lòng chọn nhân viên để xóa",
                        "Cảnh báo",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            int choice = JOptionPane.showConfirmDialog(
                    null,
                    "Bạn có chắc chắn muốn xóa nhân viên: " + nvDuocChon.getTenNV() + " không?", // Giả sử model có hàm getTenNV()
                    "Xác nhận xóa",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

            if (choice == JOptionPane.YES_OPTION) {
                boolean ketQua = dao.xoaNhanVien(nvDuocChon.getMaNV());
                if (ketQua) {
                    JOptionPane.showMessageDialog(null, "Đã xóa nhân viên thành công!");
                    // xoóa xong thì phải load lại luôn
                    taiDuLieuLenBang();
                } else {
                    JOptionPane.showMessageDialog(null, "Xóa thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        this.view.addQuayLaiListener(e -> {
            AppNavigator.navigate("quan ly screen");
        });
    }
}