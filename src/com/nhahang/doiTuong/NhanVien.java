package com.nhahang.doiTuong;

public class NhanVien {
    private int maNV;
    private String tenNV;
    private int vaiTro;
    private String userName;
    private String password;

        public NhanVien() {
        }
        public NhanVien(int maNV, String tenNV, int vaiTro, String userName, String password) {
            this.maNV = maNV;
            this.tenNV = tenNV;
            this.vaiTro = vaiTro;
            this.userName = userName;
            this.password = password;
        }
        public NhanVien(int maNV, String tenNV, int vaiTro){
            this.maNV = maNV;
            this.tenNV = tenNV;
            this.vaiTro = vaiTro;
        }
        public int getMaNV() {
            return maNV;
        }
        public void setMaNV(int maNV) {
            this.maNV = maNV;
        }
        public String getTenNV() {
            return tenNV;
        }
        public void setTenNV(String tenNV) {
            this.tenNV = tenNV;
        }
        public int getVaiTro() {
            return vaiTro;
        }
        public void setVaiTro(int vaiTro) {
            this.vaiTro = vaiTro;
        }
        public String getUserName() {
            return userName;
        }
        public void setUserName(String userName) {
            this.userName = userName;
        }
        public String getPassword() {
            return password;
        }
        public void setMatKhau(String matKhau) {
            this.password = matKhau;
        }
}
