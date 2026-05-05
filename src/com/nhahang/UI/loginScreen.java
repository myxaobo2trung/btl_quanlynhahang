package com.nhahang.UI;

import com.nhahang.DAO.NhanVienDAO;
import com.nhahang.doiTuong.NhanVien;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
// màn hình login khi mở app
public class loginScreen extends JPanel {

    private JTextField user;
    private JPasswordField passWord;
    private JButton loginBtn;

    public loginScreen() {
        this.setLayout(new GridLayout(3, 1));
        this.setBorder(BorderFactory.createEmptyBorder(50, 20, 50, 20));

        Font labelFont = new Font("Arial", Font.BOLD, 16);
        Font inputFont = new Font("Arial", Font.PLAIN, 16);

        JPanel panelUser = new JPanel(new FlowLayout());
        JPanel panelPass = new JPanel(new FlowLayout());
        JPanel panelButton = new JPanel(new FlowLayout());

        JLabel userLabel = new JLabel("Tài khoản:");
        userLabel.setPreferredSize(new Dimension(90, 30));
        userLabel.setFont(labelFont);
        panelUser.add(userLabel);

        user = new JTextField(15);
        user.setPreferredSize(new Dimension(300, 40));
        user.setFont(inputFont);
        panelUser.add(user);

        JLabel passWordLabel = new JLabel("Mật khẩu:");
        passWordLabel.setPreferredSize(new Dimension(90, 30));
        passWordLabel.setFont(labelFont);
        panelPass.add(passWordLabel);

        passWord = new JPasswordField(15);
        passWord.setPreferredSize(new Dimension(300, 40));
        passWord.setFont(inputFont);
        panelPass.add(passWord);

        loginBtn = new JButton("Đăng nhập");
        loginBtn.setPreferredSize(new Dimension(150, 30));
        panelButton.add(loginBtn);

        this.add(panelUser);
        this.add(panelPass);
        this.add(panelButton);

    }

    public String getUsername() {
        return user.getText().trim();
    }

    public String getPassword() {
        return new String(passWord.getPassword()).trim();
    }
    // hàm này để khi đăng xuất sẽ xóa hết thông tin về tk và mk của acc trước đó
    public void xoaUservaPassword(){
        user.setText("");
        passWord.setText("");
    }
    public void addLoginListener(ActionListener listener) {
        loginBtn.addActionListener(listener);
    }
    // show dialog khi đăng nhập thành công
    public void showMessage(String message) {

        JLabel labelMessage = new JLabel(message);
        labelMessage.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(400, 100));

        panel.add(labelMessage, BorderLayout.CENTER);
        JOptionPane.showMessageDialog(this, panel);
    }
    // show dialog khi gặp lỗi
    public void showError(String message) {
        JLabel labelMessage = new JLabel(message);
        labelMessage.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(400, 100));

        panel.add(labelMessage, BorderLayout.CENTER);
        JOptionPane.showMessageDialog(this, panel, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
    // show dialog cảnh báo
    public void showWarning(String message) {
        JLabel labelMessage = new JLabel(message);
        labelMessage.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(400, 100));

        panel.add(labelMessage, BorderLayout.CENTER);

        JOptionPane.showMessageDialog(this, panel, "Cảnh báo", JOptionPane.WARNING_MESSAGE);
    }

}