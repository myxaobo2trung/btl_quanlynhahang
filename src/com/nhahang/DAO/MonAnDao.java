package com.nhahang.DAO;


import com.nhahang.doiTuong.MonAn;
import com.nhahang.utils.ConnectDB; // Class kết nối DB bạn vừa tạo

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MonAnDao {
    // hàm này để lấy danh sách món từ db
    public List<MonAn> layDanhSachMonAn() {
        List<MonAn> dsMon = new ArrayList<>();
        String sql = "SELECT * FROM monan";

        try (Connection conn = ConnectDB.getConnect();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                MonAn mon = new MonAn();
                mon.setMaMon(rs.getInt("MaMon"));
                mon.setTenMon(rs.getString("TenMon"));
                mon.setGiaTien(rs.getDouble("Gia"));
                // lưu các món đã lấy được từ db vào 1 list
                dsMon.add(mon);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        // trả về list đã luu
        return dsMon;
    }
    // phần thêm sửa xóa món ăn
    public boolean themMon(MonAn mon) {
        String sql = "INSERT INTO monan (MaMon, TenMon, Gia) VALUES (?, ?, ?)";

        try (Connection con = ConnectDB.getConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, mon.getMaMon());
            ps.setString(2, mon.getTenMon());
            ps.setDouble(3, mon.getGiaTien());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean suaMon(MonAn mon) {
        // Chỉ cập nhật Tên và Giá dựa trên Khóa chính là Mã Món
        String sql = "UPDATE monan SET TenMon = ?, Gia = ? WHERE MaMon = ?";

        try (Connection con = ConnectDB.getConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mon.getTenMon());
            ps.setDouble(2,mon.getGiaTien());
            ps.setInt(3, mon.getMaMon());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean xoaMon(int maMon) {
        String sql = "DELETE FROM monan WHERE MaMon = ?";

        try (Connection con = ConnectDB.getConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, maMon);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
