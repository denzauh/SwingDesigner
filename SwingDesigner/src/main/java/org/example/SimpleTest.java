package org.example;

import javax.swing.*;
import java.awt.*;

public class SimpleTest {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Simple Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        JLabel label = new JLabel("Tekst początkowy");
        JButton button = new JButton("Kliknij mnie");

        button.addActionListener(e -> label.setText("Witaj w Swing!"));

        panel.add(label);
        panel.add(button);

        frame.setContentPane(panel);

        frame.setVisible(true);
    }
}