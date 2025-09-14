package org.lxnp.jscreen;

import java.awt.*;

public class ColorSelector {
    private final Color color;
    private final String targetId;

    public ColorSelector(Color color, String targetId) {
        this.color = color;
        this.targetId = targetId;
    }

    public void apply(JScreenObjects objects) {
        JScreenText target = objects.TEXTS.get(targetId);
        if (target != null) {
            target.getComponent().setForeground(color);
            System.out.println("Color changed to: " + color);
        }
    }
}
