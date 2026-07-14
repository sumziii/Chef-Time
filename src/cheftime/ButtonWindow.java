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
import javax.swing.SwingConstants;

public class ButtonWindow extends JFrame {
    public ButtonWindow() {
        JLabel title;
        JPanel panel;
        JButton whiteRiceButton;
        JButton brownRiceButton;
        JButton quinoaButton;
        JButton eggNoodlesButton;
        JButton pastaButton;
        JButton softEggButton;
        JButton mediumEggButton;
        JButton hardEggButton;

        this.setTitle("Chef Time");
        this.setSize(400,500);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(255, 245, 230));
        panel.setBorder(new EmptyBorder(20, 30, 20, 30));

        title = new JLabel("Chef Time", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(new Color(90, 70, 60));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        

        whiteRiceButton = makeButton("White Rice (18 min)", new Color(255, 236, 210));
        brownRiceButton = makeButton("Brown Rice (45 min)", new Color(232, 213, 196));
        pastaButton = makeButton("Pasta (10 min)", new Color(255, 222, 226));
        eggNoodlesButton = makeButton("Egg Noodles (8 min)", new Color(255, 244, 200));
        quinoaButton = makeButton("Quinoa (15 min)", new Color(232, 213, 196));
        softEggButton = makeButton("Soft-Boiled Egg (6 min)", new Color(214, 240, 220));
        mediumEggButton = makeButton("Medium-Boiled Egg (8 min)", new Color(214, 240, 220));
        hardEggButton = makeButton("Hard-Boiled Egg (12 min)", new Color(214, 240, 220));

        panel.add(title);
        panel.add(makeSpacer());
        panel.add(whiteRiceButton);
        panel.add(makeSpacer());
        panel.add(brownRiceButton);
        panel.add(makeSpacer());
        panel.add(quinoaButton);
        panel.add(makeSpacer());
        panel.add(pastaButton);
        panel.add(makeSpacer());
        panel.add(eggNoodlesButton);
        panel.add(makeSpacer());
        panel.add(softEggButton);
        panel.add(makeSpacer());
        panel.add(mediumEggButton);
        panel.add(makeSpacer());
        panel.add(hardEggButton);

        this.add(panel);
        

    }

    private JButton makeButton(String text, Color backgroundColor) {

        JButton button;

        button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 16));
        button.setBackground(backgroundColor);
        button.setForeground(new Color(80, 60, 50));
        button.setFocusPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(320, 50));
        button.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        return button;
    }

     private JPanel makeSpacer() {

        JPanel spacer;

        spacer = new JPanel();
        spacer.setPreferredSize(new java.awt.Dimension(0, 10));
        spacer.setOpaque(false);

        return spacer;
     }
    
}
