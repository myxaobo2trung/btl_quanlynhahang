package com.nhahang.Controller;


import com.nhahang.DAO.NhanVienDAO;
import com.nhahang.UI.loginScreen;
import com.nhahang.doiTuong.NhanVien;
import com.nhahang.utils.AppNavigator;
import com.nhahang.utils.Session;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginController {

    private loginScreen view;
    private NhanVienDAO dao;
    // hàm tạo
    public LoginController(loginScreen view) {
        this.view = view;
        this.dao = new NhanVienDAO();
        this.view.addLoginListener(new LoginListener());
    }
    // xử lý phần check đnăg nhập
    class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = view.getUsername();
            String password = view.getPassword();

            if (username.isEmpty() || password.isEmpty()) {
                view.showWarning("Vui lòng nhập đầy đủ tài khoản và mật khẩu!");
                return;
            }
            NhanVien nv = dao.dangNhap(username, password);
            if (nv != null) {
                // set trạng thái user hiện tại = object nv nếu nv != null
                Session.currentUser = nv;
                view.showMessage("Đăng nhập thành công!");
                if(nv.getVaiTro() == 1){
                    // nếu vai tro = 1 là quản lý thì sẽ next sang màn hình quản lý
                    AppNavigator.navigate("quan ly screen");
                }
                else{
                    // nếu khác thì next sang màn hình nhân viên
                    AppNavigator.navigate("nhan vien screen");
                }

            } else {
                // looix
                view.showError("Tài khoản hoặc mật khẩu không chính xác!");
            }
        }
    }
    // nếu đăng xuất thì sẽ reset
    public void resetFormDangNhap(){
        view.xoaUservaPassword();
    }

}
