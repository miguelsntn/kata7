package software.ulpgc.kata7;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    public static void main(String[] args) {
        new Main().setVisible(true);
    }
    public Main() throws HeadlessException {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Kata 7");
        this.setSize(800, 600);
        this.setLocationRelativeTo(null);
    try {
        Image windowIcon = new ImageIcon(getClass().getResource("/ejecutable.png")).getImage();
        this.setIconImage(windowIcon);
    } catch(Exception e) {
        System.err.println(e);
    }
    this.setLayout(new BorderLayout());
    JLabel titleLabel = new JLabel("Kata 7", SwingConstants.CENTER);
    titleLabel.setFont(new

    Font("Arial",Font.BOLD,50));
    titleLabel.setBorder(BorderFactory.createEmptyBorder(20,0,20,0));
    this.add(titleLabel, BorderLayout.NORTH);

    ImageIcon internalImage = new ImageIcon(getClass().getResource("/Cine.png"));
    JLabel imageLabel = new JLabel(internalImage);
    imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
    this.add(imageLabel, BorderLayout.CENTER);
  }
}
