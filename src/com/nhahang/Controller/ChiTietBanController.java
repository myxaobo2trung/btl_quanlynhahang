package com.nhahang.Controller;



import com.nhahang.DAO.BanDAO;
import com.nhahang.DAO.ChiTietHoaDonDAO;
import com.nhahang.DAO.HoaDonDAO;
import com.nhahang.DAO.MonAnDao;
import com.nhahang.UI.nhanVienUI.ChiTietBanPanel;
import com.nhahang.doiTuong.*;
import com.nhahang.utils.AppNavigator;
import com.nhahang.utils.Session;

import javax.swing.*;
import java.util.List;

public class ChiTietBanController {

    private ChiTietBanPanel view;
    private DanhSachBanController dsBanCtrl;
    private BanAn banHienTai ;
    private ThanhToanController ttCtrl;
    public ChiTietBanController(ChiTietBanPanel view) {
        this.view = view;
        khoiTaoSuKien();
        loadMenu();
    }
    public void setDanhSachBanController(DanhSachBanController dsBanCtrl){
        this.dsBanCtrl = dsBanCtrl;
    }
    public void setThanhToanController(ThanhToanController ttCtrl){
        this.ttCtrl = ttCtrl;
    }
    // hàm này để set thông tin cho bàn đang chọn
    public void setBanDangChon(BanAn ban) {
        this.banHienTai = ban;
        this.view.resetGiaoDien();
        this.view.lblTenBan.setText(ban.getTenBan());
        // sẽ tạo 1 hóa đơn mà chưa được thanh toán để kiêểm tra
        HoaDonDAO hdDao = new HoaDonDAO();
        int maHD = hdDao.layMaHDChuaThanhToan(ban.getMaBan());
        // nếu bàn đó chưa thanh toán
        if(maHD > 0){
            ChiTietHoaDonDAO ctDao = new ChiTietHoaDonDAO();
            List<ChiTietHoaDon> dsMon = ctDao.layDanhSachChiTietTheoMaHD(maHD);
            BanDAO banDao = new BanDAO();
            // dùng DAO lấy số người hiện ta
            int soNguoiHienTai = banDao.laySoNguoiCuaBan(ban.getMaBan());
           // hiển thị số người lên màn hình
            this.view.setSoNguoi("" + soNguoiHienTai);

            double tongTien = 0;
            //hiển thị lên giao diện gọi món
            for (ChiTietHoaDon ct : dsMon) {
                String textHienThi = ct.getTenMon() + " - " + ct.getDonGia() + " đ (x" + ct.getSoLuong() + ")";
                this.view.themMonVaoDanhSach(textHienThi);
                tongTien += (ct.getDonGia() * ct.getSoLuong());
            }
            capNhatTongTien(dsMon);
            // cập nhật lại giao diện tổng tiền hiển thị lên giao diện
            this.view.lblTongTien.setText(String.format("%.0f", tongTien));
        }else{ // nêếu bàn đã thanh toán rồi
            this.view.setSoNguoi("0");
            this.view.lblTongTien.setText("0");
        }
    }
    // khởi tạo các sự kiện
    private void khoiTaoSuKien() {
        // sự kiện nút thanh toán
        this.view.btnThanhToan.addActionListener(e -> {
            String tongTien = view.lblTongTien.getText();
            int maBan = banHienTai.getMaBan();
            String tenBan = banHienTai.getTenBan();
            int soNguoi = banHienTai.getSoNguoi();
            StringBuilder hoaDonChiTiet = new StringBuilder();
            // thêm tiêu đề
            hoaDonChiTiet.append("--- HÓA ĐƠN CHI TIẾT ---\n\n");
            HoaDonDAO hdDAO = new HoaDonDAO();
            int maHD = hdDAO.layMaHDChuaThanhToan(maBan);
            // nếu bàn chưa thanh toán
            if(maHD > 0){
                ChiTietHoaDonDAO ctDao = new ChiTietHoaDonDAO();
                List<ChiTietHoaDon> dsMon = ctDao.layDanhSachChiTietTheoMaHD(maHD);
                // thêm các món vào chi tiết hóa đơn trong db
                for (ChiTietHoaDon mon : dsMon) {
                    hoaDonChiTiet.append("- ").append(mon.getTenMon())
                            .append(" : ").append(mon.getDonGia()).append(" đ\n");
                }
            }else{
                hoaDonChiTiet.append("Chưa gọi món nào.");
            }
            // nếu có thanh toán controller khác null th sẽ set thoong tin thanh toán cho bàn đó
            if(ttCtrl != null){
                ttCtrl.setThongTinThanhToan(maBan, tenBan, soNguoi, tongTien, hoaDonChiTiet.toString());
            }
            AppNavigator.navigate("thanh toan screen");
        });
        // sự kiện nút nhập số người
        this.view.btnNhapSoNguoi.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(view, "Nhập số lượng khách cho " + banHienTai.getTenBan() + ":");
            // trim() dùng để cắt khoảng trống giữa nội dung
            if (input != null && !input.trim().isEmpty()) {
                try {
                    int soNguoi = Integer.parseInt(input);
                    int maBan = banHienTai.getMaBan();

                    BanDAO banDAO = new BanDAO();
                    // khi nhập số người thì sẽ cập nhật trạng thái cho bàn là có khách
                    boolean ok = banDAO.capNhatTrangThai(banHienTai.getMaBan(), soNguoi, 1);
                    if(ok){
                        int maNV = Session.currentUser.getMaNV();

                        this.view.setSoNguoi("" + soNguoi);
                        JOptionPane.showMessageDialog(view, "Đã cập nhật: " + soNguoi + " khách.");

                        // tạo 1 hóa đơn trong db
                        HoaDonDAO hdDao = new HoaDonDAO();
                        HoaDon hdMoi = new HoaDon(maNV, maBan, 0, "Chưa thanh toán");
                        hdDao.themHoaDon(hdMoi);

                        // cập nhật trạng thái bàn
                        if(dsBanCtrl != null){
                            dsBanCtrl.loadDuLieuLenGiaoDien();
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(view, "Vui lòng chỉ nhập số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        this.view.btnQuayLai.addActionListener(e ->{
            if(dsBanCtrl != null){
                dsBanCtrl.loadDuLieuLenGiaoDien();
            }
            AppNavigator.navigate("danh sach ban screen");
        });

    }
    // load menu để hiển thị lên
    private void loadMenu(){
        MonAnDao dao = new MonAnDao();
        List<MonAn> dsMon = dao.layDanhSachMonAn();
        view.danhSachMonAn(dsMon);
        for (JButton btnMon :view.dsNutMonAn){
            btnMon.addActionListener(e ->{
                if(banHienTai == null){
                    JOptionPane.showMessageDialog(view, "Vui lòng chọn bàn trước!");
                    return;
                }
                HoaDonDAO hdDAO = new HoaDonDAO();
                int maHD = hdDAO.layMaHDChuaThanhToan(banHienTai.getMaBan());
                if (maHD == 0) {
                  JOptionPane.showMessageDialog(view, "Bàn này chưa mở! Vui lòng nhập số người để mở bàn.");
                    return;
                }
                MonAn monDuocChon = (MonAn) btnMon.getClientProperty("mon an data");
                ChiTietHoaDon ctMoi = new ChiTietHoaDon(
                        maHD,
                        monDuocChon.getMaMon(),
                        1,
                        monDuocChon.getGiaTien()
                );
                ChiTietHoaDonDAO ctDAO = new ChiTietHoaDonDAO();
                boolean luuThanhCong = ctDAO.themChiTiet(ctMoi);
                if(luuThanhCong){
                    setBanDangChon(banHienTai);

                }else{
                   JOptionPane.showMessageDialog(view, "Lỗi khi thêm món vào CSDL!");
                }
            });
        }
    }
    // hàm cập nhật tổng tiền  theo danh sách món
    private void capNhatTongTien(List<ChiTietHoaDon> dsMon) {
        double tongTien = 0;
        for (ChiTietHoaDon ct : dsMon) {
            tongTien += (ct.getSoLuong() * ct.getDonGia());
        }
        view.lblTongTien.setText(String.format("%.0f", tongTien));
    }
}
