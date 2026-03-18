package org.example;

import javax.swing.*;
import java.awt.*;

public class BMICalculator {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Kalkulator BMI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));

        JLabel weightLabel = new JLabel("Waga (kg):");
        JTextField weightField = new JTextField();

        JLabel heightLabel = new JLabel("Wzrost (cm):");
        JTextField heightField = new JTextField();

        JButton calculateButton = new JButton("Oblicz BMI");
        JLabel resultLabel = new JLabel("Wynik: -");

        calculateButton.addActionListener(e -> {
            try {
                double weight = Double.parseDouble(weightField.getText());
                double heightCm = Double.parseDouble(heightField.getText());

                if (weight <= 0 || heightCm <= 0) {
                    resultLabel.setText("Podaj poprawne wartości!");
                    return;
                }

                double heightM = heightCm / 100.0;
                double bmi = weight / (heightM * heightM);

                String category;
                if (bmi < 18.5) category = "Niedowaga";
                else if (bmi < 25) category = "OK";
                else if (bmi < 30) category = "Nadwaga";
                else category = "Otyłość";

                resultLabel.setText(String.format("BMI: %.2f (%s)", bmi, category));

            } catch (NumberFormatException ex) {
                resultLabel.setText("Błąd: wpisz liczby!");
            }
        });

        panel.add(weightLabel);
        panel.add(weightField);
        panel.add(heightLabel);
        panel.add(heightField);
        panel.add(calculateButton);
        panel.add(new JLabel(""));
        panel.add(resultLabel);

        frame.setContentPane(panel);
        frame.setVisible(true);
    }
}