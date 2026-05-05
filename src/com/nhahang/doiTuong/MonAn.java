package com.nhahang.doiTuong;

public class MonAn {

    private int maMon;
    private String tenMon;
    private double giaTien;

    public MonAn() {
    }
    public MonAn(int maMon, String tenMon, double giaTien) {
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.giaTien = giaTien;
    }
    public int getMaMon() {
        return maMon;
    }
    public void setMaMon(int maMon) {
        this.maMon = maMon;
    }
    public String getTenMon() {
        return tenMon;
    }
    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }
    public double getGiaTien() {
        return giaTien;
    }
    public void setGiaTien(double giaTien) {
        this.giaTien = giaTien;
    }
}
