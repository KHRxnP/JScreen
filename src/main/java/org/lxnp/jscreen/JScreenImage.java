package org.lxnp.jscreen;

import javax.swing.*;

public class JScreenImage {
    private final JLabel label;
    private String id;

    public JScreenImage(String imagePath, String id) {
        this.id = id;
        ImageIcon icon = new ImageIcon(imagePath);
        label = new JLabel(icon);
        label.setBounds(0, 0, icon.getIconWidth(), icon.getIconHeight());
    }

    public JScreenImage setSize(int width, int height) {
        ImageIcon icon = (ImageIcon) label.getIcon();
        java.awt.Image scaled = icon.getImage().getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH);
        label.setIcon(new ImageIcon(scaled));
        label.setSize(width, height);
        return this;
    }

    public JScreenImage setQuality(int width, int height) {
        ImageIcon icon = (ImageIcon) label.getIcon();
        java.awt.Image scaled = icon.getImage().getScaledInstance(width, height, java.awt.Image.SCALE_DEFAULT);
        label.setIcon(new ImageIcon(scaled));
        return this;
    }

    public JScreenImage setPosition(int x, int y) {
        label.setLocation(x, y);
        return this;
    }

    public JComponent getComponent() {
        return label;
    }
}
