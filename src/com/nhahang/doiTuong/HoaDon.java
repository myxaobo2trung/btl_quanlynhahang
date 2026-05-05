package com.nhahang.doiTuong;

public class HoaDon {

    private int maHoaDon;
    private int maNV;
    private int maBan;
    private double tongTien;
    private String trangThai;

    public HoaDon() {
    }
    public HoaDon(int maNV, int maBan, int tongTien, String trangThai) {
        this.maNV = maNV;
        this.maBan = maBan;
        this.tongTien = tongTien;
        this.trangThai = trangThai;
    }
    public HoaDon(int maHoaDon, int maNV, int maBan, int tongTien, String trangThai) {
        this.maHoaDon = maHoaDon;
        this.maNV = maNV;
        this.maBan = maBan;
        this.tongTien = tongTien;
        this.trangThai = trangThai;
    }
    public int getMaHoaDon() {
        return maHoaDon;
    }
    public void setMaHoaDon(int maHoaDon) {
        this.maHoaDon = maHoaDon;
    }
    public int getMaNV() {
        return maNV;
    }
    public void setMaNV(int maNV) {
        this.maNV = maNV;
    }
    public int getMaBan() {
        return maBan;
    }
    public void setMaBan(int maBan) {
        this.maBan = maBan;
    }
    public double getTongTien() {
        return tongTien;
    }
    public void setTongTien(int tongTien) {
        this.tongTien = tongTien;
    }
    public String getTrangThai() {
        return trangThai;
    }
    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
}