package org.lxnp.jscreen;

import javax.swing.*;
import java.awt.*;

public class JScreen {
    private final JFrame frame;
    public final JScreenObjects OBJECTS = new JScreenObjects();
    public static JScreenObjects globalObjects;

    public JScreen(String title, int width, int height, String iconPath) {
        frame = new JFrame(title);
        frame.setSize(width, height);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setVisible(true);
        ImageIcon icon = new ImageIcon(iconPath);
        frame.setIconImage(icon.getImage());
        globalObjects = OBJECTS;
    }

    public JScreenText addText(String text, String id) {
        JScreenText jt = new JScreenText(text, id);
        frame.add(jt.getComponent());
        OBJECTS.TEXTS.put(id, jt);
        return jt;
    }

    public JScreenImage addImage(String imagePath, String id) {
        JScreenImage ji = new JScreenImage(imagePath, id);
        frame.add(ji.getComponent());
        OBJECTS.IMAGES.put(id, ji);
        return ji;
    }

    public JScreenButton addButton(String text, String bgImagePath, String id) {
        JScreenButton jb = new JScreenButton(text, bgImagePath, id);
        frame.add(jb.getComponent());
        OBJECTS.BUTTONS.put(id, jb);
        return jb;
    }

    public static class EVENTS {
        public static ColorSelector ColorSelector(int r, int g, int b, int a, String targetId) {
            return new ColorSelector(new Color(r, g, b, a), targetId);
        }

        public static JScreenAnimation animation(AnimationClip[] clips, String targetId, int loopCount) {
            return new JScreenAnimation(clips, targetId, loopCount);
        }
    }

    public static class OBSERVEEVENTS {
        public static final String onClick = "onClick";
        public static final String onDoubleClick = "onDoubleClick";
        public static final String onHover = "onHover";
        public static final String onRightClick = "onRightClick";
    }
}
