package com.nhahang.Controller;

import com.nhahang.UI.loginScreen;
import com.nhahang.UI.nhanVienUI.NhanVienPanel;
import com.nhahang.utils.AppNavigator;

import javax.swing.*;

public class NhanVienController {
    private loginScreen loginView;
    private NhanVienPanel view;
    private DanhSachBanController dsBanCtrl;
    private ChamCongController chamCongCtrl;
    private LoginController loginCtrl;
    public NhanVienController(NhanVienPanel view){
        this.view = view;
        khoiTaoSuKien();
    }
    // Hàm này dùng để kết nối 2 Controller lại với nhau
    public void setDanhSachBanController(DanhSachBanController dsBanCtrl) {
        this.dsBanCtrl = dsBanCtrl;
    }
    public void setChamCongController(ChamCongController chamCongCtrl){this.chamCongCtrl = chamCongCtrl;}
    public void setLoginCtrl(LoginController loginCtrl){this.loginCtrl = loginCtrl;}
    // hàm này sẽ khởi tạo các sự kiện trong màn hình nhân viên
    private void khoiTaoSuKien(){
        //sự kiện nhấn vào nút chấm công
        this.view.addChamCongListener(e->{
            AppNavigator.navigate("cham cong screen");
            if (this.chamCongCtrl != null) {
                this.chamCongCtrl.loadDuLieuChamCong();
            }
        });
        // sự kiện nhấn vào nút danh sách bàn
        this.view.addDanhSachBanListener(e->{
            AppNavigator.navigate("danh sach ban screen");
            if(this.dsBanCtrl != null){
                this.dsBanCtrl.loadDuLieuLenGiaoDien();
            }
        });
        // sự kiện nhấn vào nút đăng xuaast
        this.view.addDangXuatListener(e->{
            int xacNhan = JOptionPane.showConfirmDialog(
                    view,
                    "Bạn có muốn đăng xuất ?",
                    "Xác nhận đăng xuất",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );
            if(xacNhan == JOptionPane.YES_OPTION){
                if(loginCtrl != null){
                    loginCtrl.resetFormDangNhap();
                }
                AppNavigator.navigate("login screen");
            }

        });
    }
}
