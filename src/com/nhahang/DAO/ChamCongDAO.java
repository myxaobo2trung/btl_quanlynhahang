package com.nhahang.DAO;

import com.nhahang.utils.ConnectDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

public class ChamCongDAO {
    // phương thức này để lưu các giờ và thời điểm chấm cong của nhân viên
    public boolean luuChamCong(int maNV, String caLam) {
        String sql = "INSERT INTO chamcong (MaNV, NgayCham, CaLam, GioVao) VALUES (?, ?, ?, ?)";
        // biến kq đại diện cho chấm công thành công hay chưa
        boolean ketQua = false;

        try (Connection conn = ConnectDB.getConnect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maNV);
            ps.setDate(2, java.sql.Date.valueOf(LocalDate.now()));
            ps.setString(3, caLam);
            ps.setTime(4, java.sql.Time.valueOf(LocalTime.now()));
            // nếu thấy có row > 0 thì
            int row = ps.executeUpdate();
            if (row > 0) {
                ketQua = true;// chấm công thành công
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ketQua;
    }

    // hàm kieemr tra xem đã chấm công hay chưa
    public boolean kiemTraDaChamCong(int maNV, String ngayLam, String caLam) {
        String sql = "SELECT COUNT(*) AS SoLuongCaDaCham FROM chamcong WHERE MaNV = ? AND NgayCham = ? AND CaLam = ?";
        boolean ketQua = false;
        try (Connection conn = ConnectDB.getConnect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maNV);
            ps.setString(2, ngayLam);
            ps.setString(3, caLam);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                ketQua = rs.getInt("SoLuongCaDaCham") > 0; // nếu > 0 thì true, và ngược lại
                 }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }
}