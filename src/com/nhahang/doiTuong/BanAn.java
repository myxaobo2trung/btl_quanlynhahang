package com.nhahang.doiTuong;

public class BanAn {

    private int maBan;
    private String tenBan;
    private int trangThai;
    private int soNguoi;

    public BanAn() {
    }
    public BanAn(int maBan, String tenBan, int trangThai, int soNguoi) {
        this.maBan = maBan;
        this.tenBan = tenBan;
        this.trangThai = trangThai;
        this.soNguoi = soNguoi;
    }
    public int getMaBan() {
        return maBan;
    }
    public void setMaBan(int maBan) {
        this.maBan = maBan;
    }
    public String getTenBan() {
        return tenBan;
    }
    public void setTenBan(String tenBan) {
        this.tenBan = tenBan;
    }
    public int isTrangThai() {
        return trangThai;
    }
    public void setTrangThai(int trangThai) {
        this.trangThai = trangThai;
    }
    public int getSoNguoi() {
        return soNguoi;
    }
    public void setSoNguoi(int soNguoi) {
        this.soNguoi = soNguoi;
    }
}
