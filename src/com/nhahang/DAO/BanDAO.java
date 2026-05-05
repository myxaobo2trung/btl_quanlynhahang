package com.nhahang.DAO;

import com.nhahang.doiTuong.BanAn; // Giả sử bạn đã có class Model Ban
import com.nhahang.utils.ConnectDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BanDAO {

    // lấy danh sách bàn từ db để hiển thị lên giao diện
    public List<BanAn> layDanhSachBan() {
        List<BanAn> danhSach = new ArrayList<>();
        String sql = "SELECT * FROM ban";
        try (Connection conn = ConnectDB.getConnect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                BanAn ban = new BanAn();
                ban.setMaBan(rs.getInt("MaBan"));
                ban.setTenBan(rs.getString("TenBan"));
                ban.setSoNguoi(rs.getInt("SoNguoi"));
                ban.setTrangThai(rs.getInt("TrangThai")); // 0: Trống, 1: Có khách
                danhSach.add(ban);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return danhSach;
    }

  // hàm này để cập nhật trạng thái ( khi có khách vào bàn or thanh toán )
    public boolean capNhatTrangThai(int maBan, int soNguoi, int trangThaiMoi) {
        String sql = "UPDATE ban SET TrangThai = ?, SoNguoi = ? WHERE MaBan = ?";
        // ban đầu bàn chưa có khách nên kq là false
        boolean ketQua = false;

        try (Connection conn = ConnectDB.getConnect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, trangThaiMoi);
            ps.setInt(2, soNguoi);
            ps.setInt(3, maBan);
            // row là các hàng trong db, nếu thấy row> 0 tức là trong db có dữ liệu thì sẽ hiển thị được
            int row = ps.executeUpdate();
            if (row > 0) {
                ketQua = true; // kq = true là bàn đang có khách
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    // hàm lấy số người để lưu laij trong app trách mất dữ liệu
    public int laySoNguoiCuaBan(int maBan) {
        String sql = "SELECT SoNguoi FROM ban WHERE MaBan = ?";
        try (Connection conn = ConnectDB.getConnect();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maBan);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("SoNguoi");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}