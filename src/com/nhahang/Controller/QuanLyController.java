package com.nhahang.Controller;

import com.nhahang.UI.quanLyUI.QuanLyPanel;
import com.nhahang.utils.AppNavigator;

import javax.swing.*;

public class QuanLyController {
    private QuanLyPanel view;
    private DanhSachBanController dsBanCtrl;
    private LoginController loginCtrl;
    public void setDsBanCtrl(DanhSachBanController dsBanCtrl) {
        this.dsBanCtrl = dsBanCtrl;
    }
    public void setLoginCtrl(LoginController loginCtrl){this.loginCtrl = loginCtrl;}
    public QuanLyController(QuanLyPanel view){
        this.view = view;
        khoiTaoSuKien();
    }
    private void khoiTaoSuKien(){
        this.view.addNhanVienListener(e ->{
            AppNavigator.navigate("them sua nhan vien screen");
        });
        this.view.addMonListener(e ->{
            AppNavigator.navigate("them sua mon screen");
        });
        this.view.addBanListener(e ->{
            if(dsBanCtrl != null){
                dsBanCtrl.loadDuLieuLenGiaoDien();
            }
            AppNavigator.navigate("danh sach ban screen");
        });
        this.view.addDangXuatListener(e ->{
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
