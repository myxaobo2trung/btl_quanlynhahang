package com.nhahang.UI;

import com.nhahang.Controller.*;
import com.nhahang.UI.nhanVienUI.*;
import com.nhahang.UI.quanLyUI.*;
import com.nhahang.utils.AppNavigator;

import javax.swing.*;
import java.awt.*;
// khởi tạo 1 Frame chính chứa toàn bộ panel của app
public class AppFrame extends JFrame {
    private JPanel cardContainer;
    private CardLayout cardLayout;

    public AppFrame(){
        setTitle("Phần mềm Quản lý Nhà hàng");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        cardLayout = new CardLayout();
        cardContainer = new JPanel(cardLayout);
        // khởi tạo 1 container chứa các cardlayout
        AppNavigator.init(cardContainer, cardLayout);
        // man hinh login
        loginScreen loginView = new loginScreen();
        LoginController loginCtrl = new LoginController(loginView);
        cardContainer.add(loginView, "login screen");
        // màn hình bên phía nhân viên
        NhanVienPanel nhanVienView = new NhanVienPanel();
        NhanVienController nvCtrl = new NhanVienController(nhanVienView);
        cardContainer.add(nhanVienView, "nhan vien screen");
        //chấm công
        ChamCongPanel chamCongView = new ChamCongPanel();
        ChamCongController chamCongCtrl = new ChamCongController(chamCongView);
        cardContainer.add(chamCongView, "cham cong screen");
        //danh sách bàn
        DanhSachBanPanel danhSachBanView = new DanhSachBanPanel();
        ChiTietBanPanel chiTietBanView = new ChiTietBanPanel();
        ThanhToanPanel thanhToanView = new ThanhToanPanel();

        ChiTietBanController ctbCtrl = new ChiTietBanController(chiTietBanView);
        DanhSachBanController dsBanCtrl = new DanhSachBanController(danhSachBanView, ctbCtrl);
        ThanhToanController ttCtrl = new ThanhToanController(thanhToanView);
        // các controller kết nối với các màn hình khác
        ctbCtrl.setDanhSachBanController(dsBanCtrl);
        ctbCtrl.setThanhToanController(ttCtrl);
        ttCtrl.setDanhSachBanController(dsBanCtrl);
        nvCtrl.setDanhSachBanController(dsBanCtrl);
        nvCtrl.setChamCongController(chamCongCtrl);
        nvCtrl.setLoginCtrl(loginCtrl);


        // màn hình bên phía quản lý
        QuanLyPanel quanLyView = new QuanLyPanel();
        QuanLyController qlCtrl = new QuanLyController(quanLyView);
        cardContainer.add(quanLyView, "quan ly screen");
        //màn hình danh sách bàn bên phía quản lý
        qlCtrl.setDsBanCtrl(dsBanCtrl);
        qlCtrl.setLoginCtrl(loginCtrl);
        // thêm sửa món
        ThemSuaMonPanel themSuaMonView = new ThemSuaMonPanel();
        FormThemSuaMonPanel formThemSuaMonView = new FormThemSuaMonPanel();
        QuanLyMonController qlMonCtrl = new QuanLyMonController(themSuaMonView);
        FormThemSuaMonController formThemSuaMonCtrl = new FormThemSuaMonController(formThemSuaMonView, qlMonCtrl);
        qlMonCtrl.setFormThemSuaMonController(formThemSuaMonCtrl);
        //thêm sửa nhân viên
        ThemSuaNhanVienPanel themSuaNhanVienView = new ThemSuaNhanVienPanel();
        FormThemSuaNhanVienPanel formThemSuaNhanVienView = new FormThemSuaNhanVienPanel();
        DanhSachNhanVienController dsNvCtrl = new DanhSachNhanVienController(themSuaNhanVienView);
        FormThemSuaNhanVienController formThemSuaNvCtrl = new FormThemSuaNhanVienController(formThemSuaNhanVienView, dsNvCtrl);
        dsNvCtrl.setFormThemSuaNhanVienController(formThemSuaNvCtrl);
        cardContainer.add(danhSachBanView, "danh sach ban screen");
        cardContainer.add(chiTietBanView, "chi tiet ban screen");
        cardContainer.add(thanhToanView, "thanh toan screen");
        cardContainer.add(themSuaMonView, "them sua mon screen");
        cardContainer.add(themSuaNhanVienView, "them sua nhan vien screen");
        cardContainer.add(formThemSuaMonView, "form them sua mon screen");
        cardContainer.add(formThemSuaNhanVienView, "form them sua nhan vien screen");

        // add container chứa các panel mà tôi thêm vào ở trên nhé
        add(cardContainer, BorderLayout.CENTER);
        setLocationRelativeTo(null);
        // màn hình khởi đầu là login screen
        AppNavigator.navigate("login screen");
    }
}
