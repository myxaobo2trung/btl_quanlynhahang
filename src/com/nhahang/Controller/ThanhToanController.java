package com.nhahang.Controller;

import com.nhahang.UI.nhanVienUI.ThanhToanPanel;
import com.nhahang.DAO.BanDAO;
import com.nhahang.DAO.HoaDonDAO;
import com.nhahang.doiTuong.BanAn;
import com.nhahang.utils.AppNavigator;

import javax.swing.*;
import java.awt.*;

public class ThanhToanController {
    private ThanhToanPanel view;
    private DanhSachBanController dsBanCtrl;
    private String tenBanHienTai = "";
    private int maBanHienTai = 0;
    private int soNguoiHienTai = 0;
    public ThanhToanController(ThanhToanPanel view) {
        this.view = view;
        khoiTaoSuKien();
    }

    public void setDanhSachBanController(DanhSachBanController dsBanCtrl) {
        this.dsBanCtrl = dsBanCtrl;
    }
    // hàm để set thông tin thanh toán
    public void setThongTinThanhToan(int maBan, String tenBan, int soNguoi, String tongTien, String chiTietMon) {
        this.maBanHienTai = maBan;
        this.tenBanHienTai = tenBan;

        this.view.lblTenBan.setText("Thanh toán: " + tenBan);
        this.view.lblTongTien.setText(tongTien + " VNĐ");
        this.view.txtHoaDon.setText(chiTietMon);
        this.view.lblSoNguoi.setText("Số người: " + soNguoi);
    }
    // khởi tạo các sự kiện trong màn hình thanh toán
    private void khoiTaoSuKien() {
        this.view.btnQuayLai.addActionListener(e -> {
            AppNavigator.navigate("chi tiet ban screen");
        });
        // nút xác nhận thanh toán
        this.view.btnXacNhan.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(view,
                    "Hoàn tất thanh toán cho " + tenBanHienTai + "?",
                    "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    // xử lý chuỗi tiền từ 15000.0 vnd thành 150000 để tính toán
                    String tienChuoi = view.lblTongTien.getText().replace(" VNĐ", "").replace(".", "").trim();
                    double tongTien = Double.parseDouble(tienChuoi);
                    // lưu hóa đơn vào db
                    HoaDonDAO hoaDonDAO = new HoaDonDAO();
                    boolean luuHoaDonXong = hoaDonDAO.thanhToan(maBanHienTai, tongTien);

                    if (luuHoaDonXong) {
                       // sau khi lưu thành công thì sẽ cập nhật trạng thasi của bàn
                        BanDAO banDAO = new BanDAO();
                        banDAO.capNhatTrangThai(maBanHienTai, soNguoiHienTai,0);
                        JOptionPane.showMessageDialog(view, "Thanh toán thành công! Đã lưu doanh thu.");
                        if (dsBanCtrl != null) {
                            dsBanCtrl.loadDuLieuLenGiaoDien();
                        }
                        AppNavigator.navigate("danh sach ban screen");
                    } else {
                        JOptionPane.showMessageDialog(view, "Lỗi cập nhật hóa đơn!", "Lỗi DB", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(view, "Lỗi đọc số tiền!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        });
    }
}