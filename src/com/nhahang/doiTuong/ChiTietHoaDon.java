package com.nhahang.doiTuong;

public class ChiTietHoaDon {

    private int maCTHD;
    private int maHD;
    private int maMon;
    private int soLuong;
    private double donGia;
    //biến này để hiển thị tên món lên màn hình, nếu không thì màn hình chỉ in mã món
    private String tenMon;

    public ChiTietHoaDon() {
    }
    public ChiTietHoaDon(int maHD, int maMon, int soLuong, double donGia) {
        this.maHD = maHD;
        this.maMon = maMon;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }
    public ChiTietHoaDon(int maHD, int maMon, double donGia) {
        this.maHD = maHD;
        this.maMon = maMon;
        this.donGia = donGia;
    }
    public ChiTietHoaDon(int maCTHD, int maHD, int maMon, int soLuong, double donGia, String tenMon) {
        this.maCTHD = maCTHD;
        this.maHD = maHD;
        this.maMon = maMon;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.tenMon = tenMon;
    }
    public int getMaCTHD() {
        return maCTHD;
    }
    public void setMaCTHD(int maCTHD) {
        this.maCTHD = maCTHD;
    }
    public int getMaHD() {
        return maHD;
    }
    public void setMaHD(int maHD) {
        this.maHD = maHD;
    }
    public int getMaMon() {
        return maMon;
    }
    public void setMaMon(int maMon) {
        this.maMon = maMon;
    }
    public int getSoLuong() {
        return soLuong;
    }
    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
    public double getDonGia() {
        return donGia;
    }
    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }
    public String getTenMon() {
        return tenMon;
    }
    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }
}