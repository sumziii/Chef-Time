package cheftime;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.BoxLayout;
import javax.swing.border.EmptyBorder;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.Font;
import java.awt.Component;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

public class MainWindow extends JFrame {

    public MainWindow () {
        
        JLabel title;
        JPanel panel;
        JLabel subtitle;
        JButton chooseDishButton;
        JButton customButton;

        this.setTitle("Chef Time");
        this.setSize(420,320);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);


        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(255, 245, 230));
        panel.setBorder(new EmptyBorder(10, 30, 10, 30));

        title = new JLabel("Chef Time", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 60));
        title.setForeground(new Color(90, 70, 60));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        subtitle = new JLabel ("What are we cooking today?", SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 30 ));
        subtitle.setForeground(new Color(140, 110, 90));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        chooseDishButton = makeButton("Choose a Dish!", new Color(214, 240, 220));
        customButton = makeButton("Custom Timer", new Color(220, 230, 250));

        chooseDishButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ButtonWindow dishWindow = new ButtonWindow();
                dishWindow.setVisible(true);
                dispose();
            }
        });

        panel.add(title);
        panel.add(javax.swing.Box.createRigidArea(new Dimension(0, 10)));
        panel.add(subtitle);
        panel.add(javax.swing.Box.createRigidArea(new Dimension(0, 30)));
        panel.add(chooseDishButton);
        panel.add(javax.swing.Box.createRigidArea(new Dimension(0, 12)));
        panel.add(customButton);

        this.add(panel);

        return;
    }

    private JButton makeButton(String text, Color backgroundColor) {

        JButton button;

        button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 20));
        button.setBackground(backgroundColor);
        button.setForeground(new Color(80, 60, 50));
        button.setFocusPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(320, 40));
        button.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        return button;
    }


     
}