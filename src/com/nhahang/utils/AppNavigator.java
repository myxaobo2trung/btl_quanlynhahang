package com.nhahang.utils;

import javax.smartcardio.Card;
import javax.swing.*;
import java.awt.*;

public class AppNavigator {
    private static JPanel container;
    private static CardLayout layout;
    // khởi tạo layout mà tôi chọn nhé, vd là card layout
    public static void init(JPanel mainContainer, CardLayout cardLayout){
        container = mainContainer;
        layout = cardLayout;
    }
    // hàm này để điều hướng các màn hình
    public static void navigate(String screenName){
        if(container != null && layout != null){
            layout.show(container, screenName);
        }
    }
}
