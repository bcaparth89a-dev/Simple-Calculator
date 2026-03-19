package ui;

import service.CalculatorService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorUI extends JFrame {

    private JTextField display;
    private CalculatorService service;

    public CalculatorUI() {
        service = new CalculatorService();

        setTitle("Professional Calculator");
        setSize(350, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // DISPLAY
        display = new JTextField();
        display.setFont(new Font("Segoe UI", Font.BOLD, 28));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(30,30,30));
        display.setForeground(Color.GREEN);
        display.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        add(display, BorderLayout.NORTH);

        // BUTTON PANEL
        JPanel panel = new JPanel(new GridLayout(5,4,10,10));
        panel.setBackground(new Color(20,20,20));
        panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        String[] buttons = {
                "C","⌫","%","/",
                "7","8","9","*",
                "4","5","6","-",
                "1","2","3","+",
                "0",".","="
        };

        for(String text : buttons){
            JButton btn = createButton(text);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);

        // 🔥 NEW: KEYBOARD SUPPORT
        setupKeyBindings();

        setVisible(true);
    }

    private JButton createButton(String text){
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(50,50,50));
        btn.setForeground(Color.WHITE);

        btn.addActionListener(e -> handle(text));

        return btn;
    }

    private void handle(String value){
        switch (value){
            case "=":
                calculate();
                break;
            case "C":
                display.setText("");
                break;
            case "⌫":
                backspace();
                break;
            default:
                display.setText(display.getText() + value);
        }
    }

    private void calculate(){
        display.setText(service.calculate(display.getText()));
    }

    private void backspace(){
        String text = display.getText();
        if(!text.isEmpty()){
            display.setText(text.substring(0, text.length()-1));
        }
    }

    // 🔥 KEYBOARD SUPPORT (PRO LEVEL)
    private void setupKeyBindings() {

        JComponent comp = this.getRootPane();

        InputMap im = comp.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = comp.getActionMap();

        // Numbers
        for (char c = '0'; c <= '9'; c++) {
            char key = c;
            im.put(KeyStroke.getKeyStroke(key), "num_" + key);
            am.put("num_" + key, new AbstractAction() {
                public void actionPerformed(ActionEvent e) {
                    display.setText(display.getText() + key);
                }
            });
        }

        // Operators
        String ops = "+-*/.%";
        for (char op : ops.toCharArray()) {
            im.put(KeyStroke.getKeyStroke(op), "op_" + op);
            am.put("op_" + op, new AbstractAction() {
                public void actionPerformed(ActionEvent e) {
                    display.setText(display.getText() + op);
                }
            });
        }

        // Enter (=)
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "equals");
        am.put("equals", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                calculate();
            }
        });

        // Backspace
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_BACK_SPACE, 0), "back");
        am.put("back", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                backspace();
            }
        });

        // Clear (C + ESC)
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "clear");
        im.put(KeyStroke.getKeyStroke('c'), "clear");

        am.put("clear", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                display.setText("");
            }
        });
    }
}