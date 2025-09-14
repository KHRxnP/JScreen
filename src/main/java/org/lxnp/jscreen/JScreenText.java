package org.lxnp.jscreen;

import javax.swing.*;

public class JScreenText {
    private final JLabel label;
    private final String id;
    private String eventType;
    private Object event;

    public JScreenText(String text, String id) {
        this.id = id;
        label = new JLabel(text);
        label.setBounds(0, 0, 300, 40);
    }

    public JScreenText setFont(String fontName) {
        label.setFont(new java.awt.Font(fontName, java.awt.Font.PLAIN, label.getFont().getSize()));
        return this;
    }

    public JScreenText setFontSize(int size) {
        label.setFont(label.getFont().deriveFont((float) size));
        return this;
    }

    public JScreenText setPositionAndSize(int x, int y, int width, int height) {
        label.setBounds(x, y, width, height);
        return this;
    }

    public JScreenText setPositionAndSize(int x, int y) {
        label.setBounds(x, y, label.getWidth(), label.getHeight());
        return this;
    }

    public JScreenText observeEvent(String eventType) {
        this.eventType = eventType;
        return this;
    }

    public JScreenText executeEvent(Object event) {
        this.event = event;
        JScreenEvents.registerOnce(label, eventType, event, JScreen.globalObjects, id);
        return this;
    }

    public JComponent getComponent() {
        return label;
    }
}
