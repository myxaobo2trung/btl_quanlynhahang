package com.nhahang.Controller;

import com.nhahang.DAO.BanDAO;
import com.nhahang.UI.nhanVienUI.DanhSachBanPanel;
// Import formQuanLyban của bạn vào đây
import com.nhahang.UI.quanLyUI.DanhSachBanPanelQL;
import com.nhahang.doiTuong.BanAn;
import com.nhahang.utils.AppNavigator;
import com.nhahang.utils.Session;

import javax.swing.*;
import java.util.List;


public class DanhSachBanController {
    private DanhSachBanPanel view;
    private DanhSachBanPanelQL dsBanView;
    private ChiTietBanController qlBanCtrl;
    // hàm tạo
    public DanhSachBanController(DanhSachBanPanel view, ChiTietBanController qlBanCtrl) {
        this.view = view;
        this.qlBanCtrl = qlBanCtrl;

        this.view.btnQuayLai.addActionListener(e ->{
            if(Session.currentUser != null){
                int vaiTro = Session.currentUser.getVaiTro();
                if(vaiTro == 1){
                    AppNavigator.navigate("quan ly screen");
                }else{
                    AppNavigator.navigate("nhan vien screen");
                }
            }

        });
    }

    // hàm này để load dữ liệu lấy từ db để hiển thị lên giao diện
    public void loadDuLieuLenGiaoDien() {
        BanDAO banDAO = new BanDAO();
        List<BanAn> dsBan = banDAO.layDanhSachBan();
        view.danhSachBan(dsBan);
        // cho hàm này vào để xử lý sự kiện cho danh sách bàn
        xuLySuKien();
    }
    // hàm để xử lý sự kiện người dùng nhấn vào bàn
    public void xuLySuKien(){
        for (JButton btn : view.dsNutBan){
            // gắn listener cho mỗi bàn
            btn.addActionListener(e ->{
                BanAn banDangChon = (BanAn) btn.getClientProperty("ban data");// lấy data mà đã được put vào
                if(banDangChon != null && qlBanCtrl != null){
                    qlBanCtrl.setBanDangChon(banDangChon);
                    // chuyển hướng sang màn hình chi tiết bàn
                    AppNavigator.navigate("chi tiet ban screen");
                }
            });
        }
    }

}
