package org.lxnp.jscreen;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JScreenAnimation {
    private final AnimationClip[] clips;
    private final String targetId;
    private final int loopCount;
    private Font initFont;
    private float initFontSize;

    public JScreenAnimation(AnimationClip[] clips, String targetId, int loopCount) {
        this.clips = clips;
        this.targetId = targetId;
        this.loopCount = loopCount;
    }

    public void apply(JScreenObjects objects) {
        JComponent comp = findComponent(objects);
        if (comp == null) return;
        int initW = comp.getPreferredSize().width;
        int initH = comp.getPreferredSize().height;
        this.initFont = comp.getFont();
        this.initFontSize = initFont.getSize2D();

        runAnimation(comp, 0, 0, initW, initH);
    }

    private void runAnimation(JComponent comp, int currentLoop, int clipIndex,
                              int initW, int initH) {
        if (clipIndex >= clips.length) {
            if (loopCount < 0 || currentLoop + 1 < loopCount) {
                runAnimation(comp, currentLoop + 1, 0, initW, initH);
            }
            return;
        }

        AnimationClip clip = clips[clipIndex];
        AnimationClip prev = (clipIndex == 0)
                ? new AnimationClip(comp.getX(), comp.getY(), 1.0, 1f, 0, AnimationClip.Easing.LINEAR)
                : clips[clipIndex - 1];


        int duration = (clipIndex == 0) ? clip.timeLine : clip.timeLine - clips[clipIndex - 1].timeLine;

        animateStep(comp, prev, clip, duration, initW, initH, () ->
                runAnimation(comp, currentLoop, clipIndex + 1, initW, initH)
        );
    }




    private void animateStep(JComponent comp, AnimationClip from, AnimationClip to, int duration, int initW, int initH, Runnable onComplete) {
        int steps = duration / 16; // 約60FPS
        int[] counter = {0};

        Timer timer = new Timer(16, null);
        timer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                double t = (double) counter[0] / steps;
                double easedT = AnimationClip.easingValue(t, to.easing);

                double scale = from.scale + (to.scale - from.scale) * easedT;
                float opacity = (float) (from.opacity + (to.opacity - from.opacity) * easedT);
                int scsW = (int)(initW * scale);
                int scsH = (int)(initH * scale);
                int cntX = (int)(from.posX + (to.posX - from.posX) * easedT);
                int cntY = (int)(from.posY + (to.posY - from.posY) * easedT);
                int x = cntX - scsW / 2;
                int y = cntY - scsH / 2;

                float scaledSize = (float)(initFontSize * scale);
                Font newFont = initFont.deriveFont(scaledSize);
                comp.setFont(newFont);

                comp.setBounds(x, y, scsW, scsH);
                comp.putClientProperty("alpha", opacity);
                comp.repaint();
                System.out.println("Position: " + x + "," + y + "Size: " + comp.getWidth() + "x" + comp.getHeight());

                counter[0]++;
                if (counter[0] >= steps){
                    timer.stop();
                    if (onComplete != null) onComplete.run();
                }
            }
        });
        timer.start();
    }

    private JComponent findComponent(JScreenObjects objects) {
        if (objects.TEXTS.containsKey(targetId)) return objects.TEXTS.get(targetId).getComponent();
        if (objects.IMAGES.containsKey(targetId)) return objects.IMAGES.get(targetId).getComponent();
        if (objects.BUTTONS.containsKey(targetId)) return objects.BUTTONS.get(targetId).getComponent();
        return null;
    }
}
