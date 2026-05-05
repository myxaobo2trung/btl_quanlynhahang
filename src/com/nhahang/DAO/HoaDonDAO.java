package com.nhahang.DAO;

import com.nhahang.doiTuong.HoaDon;
import com.nhahang.utils.ConnectDB;

import java.sql.*;

public class HoaDonDAO {
    // hàm này để thêm hóa đơn vào db
    public boolean themHoaDon(HoaDon hd){
        String sql = "INSERT INTO hoadon (MaBan, MaNV, TongTien, TrangThai) VALUES (?, ?, ?, ?)";
        int ketQuaDaThem = 0;
        try (Connection conn = ConnectDB.getConnect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, hd.getMaBan());
            ps.setInt(2, hd.getMaNV());
            ps.setDouble(3, hd.getTongTien());
            ps.setString(4, hd.getTrangThai());
            ketQuaDaThem = ps.executeUpdate();
            if(ketQuaDaThem > 0){
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return false;
    }
    // hàm này để set trạng thái của bàn khi thanh toán
    public boolean thanhToan(int maBan, double tongTien){
        String sql = "UPDATE hoadon SET TrangThai = 'Đã thanh toán', TongTien = ? " +
                "WHERE MaBan = ? AND TrangThai = 'Chưa thanh toán'";
        int kq = 0;
        try (Connection conn = ConnectDB.getConnect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, tongTien);
            ps.setInt(2, maBan);
            kq = ps.executeUpdate();
            if(kq > 0){
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return false;
    }
    //hàm này có tac dụng check xem bàn mà tôi truyền vào đó có khách chưa
    public int layMaHDChuaThanhToan(int maBan){
        // Câu lệnh SQL: Tìm MaHD của bàn X với điều kiện chưa thanh toán
        String sql = "SELECT MaHD FROM hoadon WHERE MaBan = ? AND TrangThai = N'Chưa thanh toán'";

        try (Connection conn = ConnectDB.getConnect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maBan);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("MaHD"); // trả về mã hóa đơn
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;// trả về 0 nếu bàn này trống hoặc k có khách
    }
}
