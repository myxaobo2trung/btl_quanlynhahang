package com.nhahang.Controller;

import com.nhahang.UI.quanLyUI.QuanLyPanel;
import com.nhahang.utils.AppNavigator;

public class QuanLyController {
    private QuanLyPanel view;
    private DanhSachBanController dsBanCtrl;

    public void setDsBanCtrl(DanhSachBanController dsBanCtrl) {
        this.dsBanCtrl = dsBanCtrl;
    }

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

        });
    }

}
