package com.nhahang.Controller;

import com.nhahang.DAO.ChamCongDAO;
import com.nhahang.UI.nhanVienUI.ChamCongPanel;
import com.nhahang.utils.AppNavigator;
import com.nhahang.utils.Session;
import javax.swing.JOptionPane;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ChamCongController {
    private ChamCongPanel view;

    public ChamCongController(ChamCongPanel view) {
        this.view = view;
        // check sự kiện cho các ca trong danh sách ca
        for (int i = 0; i < view.dsNutChamCong.size(); i++) {
            // biến hằng số index
            final int index = i;
            // gắn listener cho mỗi nút
            view.dsNutChamCong.get(index).addActionListener(e -> {
                // check trạng thái xem người dùng đăng nhập chưa
                if(Session.currentUser == null) {
                    JOptionPane.showMessageDialog(view, "Vui lòng đăng nhập để chấm công!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                //id nhân viên sẽ bằng nhân viên hiện lại và dùng hàm getmanv()
                int idNhanVien = Session.currentUser.getMaNV();
                String caLam = view.danhSachCa[index]; // lấy ca làm cho vào biến
                // dùng DAO để lưu chấm công vào cho vào db
                 ChamCongDAO dao = new ChamCongDAO();
                 boolean thanhCong = dao.luuChamCong(idNhanVien, caLam);
                 // if else nếu chấm công thành công
                if(thanhCong) {
                    // lấy thời gian hiện tại
                    LocalTime now = LocalTime.now();
                    // lấy giờ phút hiện tại
                    String gioVao = now.format(DateTimeFormatter.ofPattern("HH:mm"));
                    // sau khi chấm công thành công thì sẽ thay đổi màu nút và text trong nút
                    view.dsNutChamCong.get(index).setText("Đã vào lúc " + gioVao);
                    view.dsNutChamCong.get(index).setBackground(Color.GRAY);
                    view.dsNutChamCong.get(index).setForeground(Color.WHITE);
                    view.dsNutChamCong.get(index).setEnabled(false);

                    JOptionPane.showMessageDialog(view, "Chấm công thành công ca: " + caLam);
                } else {
                    JOptionPane.showMessageDialog(view, "Lỗi kết nối cơ sở dữ liệu!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            });
        }
        // gắn sự kiện khi nhấn nút quay lại
        view.btnQuayLai.addActionListener(e ->{
            // quay lại màn hình nhân viên
            AppNavigator.navigate("nhan vien screen");
        });

    }
    //hàm để xử lý dữ liệu chấm công
    public void loadDuLieuChamCong() {
        int maNV = Session.currentUser.getMaNV();
        // lấy thời gian ngày hiện tại
        String homNay = LocalDate.now().toString();
        ChamCongDAO dao = new ChamCongDAO();
        // lặp qua các ca làm viêc để kiểm tra
        for (int i = 0; i < view.danhSachCa.length; i++) {
            String tenCa = view.danhSachCa[i];
            // check xem db nhân viên đã chấm công chưa
            boolean daCham = dao.kiemTraDaChamCong(maNV, homNay, tenCa);

            //cập nhật trạng thái với các ca tương ứng
            view.capNhatTrangThaiNut(i, daCham);
        }
        view.revalidate();
        view.repaint();
    }

}