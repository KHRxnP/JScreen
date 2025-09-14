package org.lxnp.jscreen;

import javax.swing.*;
import java.awt.event.*;
public class JScreenEvents {

    public static void registerOnce(JComponent component, String eventType, Object event, JScreenObjects objects, String targetId) {
        MouseAdapter listener = switch (eventType) {
            case JScreen.OBSERVEEVENTS.onClick -> new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 1) {
                        execute(event, objects, targetId);
                        component.removeMouseListener(this);
                    }
                }
            };
            case JScreen.OBSERVEEVENTS.onDoubleClick -> new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (e.getClickCount() == 2) {
                        execute(event, objects, targetId);
                        component.removeMouseListener(this);
                    }
                }
            };
            case JScreen.OBSERVEEVENTS.onHover -> new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    execute(event, objects, targetId);
                    component.removeMouseListener(this);
                }
            };
            case JScreen.OBSERVEEVENTS.onRightClick -> new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    if (SwingUtilities.isRightMouseButton(e)) {
                        execute(event, objects, targetId);
                        component.removeMouseListener(this);
                    }
                }
            };
            default -> null;
        };

        if (listener != null) {
            component.addMouseListener(listener);
        } else {
            System.out.println("未対応のイベントタイプ: " + eventType);
        }
    }

    private static void execute(Object event, JScreenObjects objects, String targetId) {
        if (event instanceof ColorSelector cs) {
            cs.apply(objects);
        } else if (event instanceof JScreenAnimation anim) {
            anim.apply(objects);
        } else {
            System.out.println("未対応のイベントオブジェクト: " + event.getClass().getSimpleName());
        }
    }
}
