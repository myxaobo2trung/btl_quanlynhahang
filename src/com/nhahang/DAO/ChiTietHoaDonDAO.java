package com.nhahang.DAO;

import com.nhahang.doiTuong.ChiTietHoaDon;
import com.nhahang.utils.ConnectDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ChiTietHoaDonDAO {
    // hàm này để thêm các chi tiết của hóa đơn vào table chi tiết hóa đơn trong db
    public boolean themChiTiet(ChiTietHoaDon ct){
        String sql = "INSERT INTO chitiethoadon (MaHD, MaMon, SoLuong, DonGia) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectDB.getConnect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ct.getMaHD());
            ps.setInt(2, ct.getMaMon());
            ps.setInt(3, ct.getSoLuong());
            ps.setDouble(4, ct.getDonGia());

            int row = ps.executeUpdate();
            if (row>0){
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return false;
    }
    // hàm này để lấy dữ liêu từ db để hiển thị lên panel thanh toán
    public List<ChiTietHoaDon> layDanhSachChiTietTheoMaHD(int maHD){
        List<ChiTietHoaDon> dsChiTiet = new ArrayList();

        // Dùng lệnh JOIN để móc sang bảng mon_an, lấy cái 'TenMon' mang về hiển thị
        String sql = "SELECT ct.MaCTHD, ct.MaHD, ct.MaMon, ct.SoLuong, ct.DonGia, m.TenMon " +
                "FROM chitiethoadon ct " +
                "JOIN monan m ON ct.MaMon = m.MaMon " +
                "WHERE ct.MaHD = ?";

        try (Connection conn = ConnectDB.getConnect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maHD);
            ResultSet rs = ps.executeQuery();
            // lấy các dữ lieuej từ db về
            while (rs.next()) {
                int maCTHD = rs.getInt("MaCTHD");
                int maHD_db = rs.getInt("MaHD");
                int maMon = rs.getInt("MaMon");
                int soLuong = rs.getInt("SoLuong");
                double donGia = rs.getDouble("DonGia");
                String tenMon = rs.getString("TenMon");

                // các data lấy được từ db sẽ được gói vào 1 hàm tạo
                ChiTietHoaDon ct = new ChiTietHoaDon(maCTHD, maHD_db, maMon, soLuong, donGia, tenMon);
                //add gói data ở trên vào 1 list là dsChiTiet
                dsChiTiet.add(ct);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dsChiTiet;
    }
}
