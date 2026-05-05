package com.nhahang.Controller;

import com.nhahang.UI.quanLyUI.FormThemSuaMonPanel;
import com.nhahang.UI.quanLyUI.ThemSuaMonPanel;
import com.nhahang.DAO.MonAnDao;
import com.nhahang.doiTuong.MonAn;
import com.nhahang.utils.AppNavigator;

import javax.swing.*;
import java.util.List;

public class QuanLyMonController {

    private ThemSuaMonPanel view;
    private MonAnDao dao;
    private FormThemSuaMonController formThemSuaMonController;
    public QuanLyMonController(ThemSuaMonPanel view) {
        this.view = view;
        this.dao = new MonAnDao();
        taiDuLieuLenBang();
        initController();
    }
    public void setFormThemSuaMonController(FormThemSuaMonController formThemSuaMonController){
        this.formThemSuaMonController = formThemSuaMonController;
    }
    public void taiDuLieuLenBang() {
        List<MonAn> danhSach = dao.layDanhSachMonAn();
        view.hienThiDanhSachRaBang(danhSach);
    }

    private void initController() {

        this.view.addThemSuaMonListener(e -> {
            MonAn monDuocChon = view.getMonAnDangChon();
            if(monDuocChon == null){
                if(formThemSuaMonController != null) {
                    formThemSuaMonController.themMon();
                    }
                }
            else{
                System.out.println(formThemSuaMonController);
                if(formThemSuaMonController != null){
                    formThemSuaMonController.suaMon(monDuocChon);
                    }
                }

            AppNavigator.navigate("form them sua mon screen");
        });
        this.view.addXoaListener(e ->{
            MonAn monDuocChon = view.getMonAnDangChon();
            if(monDuocChon == null){
                JOptionPane.showMessageDialog(
                        null,
                        "Vui lòng chọn món để xóa",
                        "Cảnh báo",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            int choice = JOptionPane.showConfirmDialog(
                    null,
                    "Bạn có muốn xóa món: " + monDuocChon.getTenMon(),
                    "Xsc nnhận",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );
            if(choice == JOptionPane.YES_OPTION){
                boolean ketQua = dao.xoaMon(monDuocChon.getMaMon());
                if(ketQua){
                    JOptionPane.showMessageDialog(
                            null,
                            "Xóa thành công"
                    );
                    taiDuLieuLenBang();
                }

            }
        });

        this.view.addQuayLaiListener(e -> {
            AppNavigator.navigate("quan ly screen");
        });
    }
}