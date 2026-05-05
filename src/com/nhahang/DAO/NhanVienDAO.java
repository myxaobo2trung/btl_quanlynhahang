package com.nhahang.DAO;

import com.nhahang.doiTuong.NhanVien;
import com.nhahang.utils.ConnectDB;

import java.security.cert.PKIXReason;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NhanVienDAO {
    // hàm để check đăng nhập
    public NhanVien dangNhap(String userName, String passWord){
        String sql = "SELECT * FROM nhanvien WHERE Username = ? AND Matkhau = ? ";
        NhanVien nv = null;
        try(Connection conn = ConnectDB.getConnect(); PreparedStatement ps = conn.prepareStatement(sql)
        ){
            ps.setString(1, userName);
            ps.setString(2, passWord);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    nv = new NhanVien();
                    nv.setMaNV(rs.getInt("MaNV"));
                    nv.setTenNV(rs.getString("TenNV"));
                    nv.setVaiTro(rs.getInt("VaiTro"));
                    nv.setUserName(rs.getString("Username"));
                    nv.setMatKhau(rs.getString("MatKhau"));
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return nv;
    }
    // hàm lấy danh sách nhân viên để hiển thị lên bảng
    public List<NhanVien> layDanhSachNhanVien(){
        List<NhanVien> dsNhanVien = new ArrayList<>();
        String sql = "SELECT * FROM NhanVien";

        try (Connection con = ConnectDB.getConnect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int maNV = rs.getInt("MaNV");
                String tenNV = rs.getString("TenNV");
                int vaiTro = rs.getInt("VaiTro");
                String username = rs.getString("Username");
                String matKhau = rs.getString("MatKhau");
                NhanVien nv = new NhanVien(maNV, tenNV, vaiTro, username, matKhau);
                //thêm các data lấy được từ db vào mảng
                dsNhanVien.add(nv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return dsNhanVien;
    }
    // hàm để thêm nhân viên
    public boolean themNhanVien(NhanVien nv) {
        String sql = "INSERT INTO NhanVien (MaNV, TenNV, VaiTro, Username, MatKhau) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConnectDB.getConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, nv.getMaNV());
            ps.setString(2, nv.getTenNV());
            ps.setInt(3, nv.getVaiTro());
            ps.setString(4, nv.getUserName());
            ps.setString(5, nv.getPassword());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // hàm để sửa nhân vin
    public boolean suaNhanVien(NhanVien nv) {
        String sql = "UPDATE NhanVien SET TenNV = ?, VaiTro = ? WHERE MaNV = ?";

        try (Connection con = ConnectDB.getConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nv.getTenNV());
            ps.setInt(2, nv.getVaiTro());
            ps.setInt(3, nv.getMaNV());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // hàm để xóa nhân viên
    public boolean xoaNhanVien(int maNV) {
        String sql = "DELETE FROM NhanVien WHERE MaNV = ?";

        try (Connection con = ConnectDB.getConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, maNV);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
