package com.navodita.game;

import javax.swing.*;
import java.awt.*;

public class WhoWinSeries {
    WhoWinSeries(String message){
        JFrame jf=new JFrame();
        jf.setSize(600,400);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(null);

        JLabel jl=new JLabel(message);
        jl.setBounds(100,100,600,50);
        jl.setFont(new Font("Arial", 1, 30));
        jl.setForeground(Color.red);
        jf.add(jl);

        jf.setVisible(true);
    }

}
