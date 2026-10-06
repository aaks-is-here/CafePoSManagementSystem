package components;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RoundedComboBox<E> extends JComboBox<E> {

    public RoundedComboBox() {

        setOpaque(false);
        setFont(new Font("Segoe UI", Font.PLAIN, 15));
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(5,15,5,15));
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0,0,getWidth(),getHeight(),20,20);

        super.paintComponent(g);

        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(new Color(220,220,220));
        g2.drawRoundRect(0,0,getWidth()-1,getHeight()-1,20,20);

        g2.dispose();
    }
}