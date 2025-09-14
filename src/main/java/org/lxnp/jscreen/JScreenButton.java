package org.lxnp.jscreen;

import javax.swing.*;

public class JScreenButton {
    private JButton button;
    private String id;

    public JScreenButton(String text, String bgImagePath, String id) {
        this.id = id;
        ImageIcon icon = new ImageIcon(bgImagePath);
        button = new JButton(text, icon);
        button.setBounds(0, 0, 200, 40);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setVerticalTextPosition(SwingConstants.CENTER);
    }

    public JScreenButton setFont(String fontName) {
        button.setFont(new java.awt.Font(fontName, java.awt.Font.PLAIN, button.getFont().getSize()));
        return this;
    }

    public JScreenButton setFontSize(int size) {
        button.setFont(button.getFont().deriveFont((float) size));
        return this;
    }

    public JScreenButton setPosition(int x, int y) {
        button.setLocation(x, y);
        return this;
    }

    public JComponent getComponent() {
        return button;
    }
}
