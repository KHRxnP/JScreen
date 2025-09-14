package org.lxnp.jscreen;

public class Main {
    public static void main(String[] args) {
        // ウィンドウ作成
        JScreen jsc = new JScreen("JScreen Demo", 600, 400, "icon.png");

        // テキスト追加
        jsc.addText("If click, I change my color", "greeting")
                .setFont("Arial")
                .setFontSize(20)
                .setPositionAndSize(200, 150)
                .observeEvent(JScreen.OBSERVEEVENTS.onHover)
                .executeEvent(JScreen.EVENTS.ColorSelector(255, 0, 0, 255, "greeting"));
        AnimationClip[] clips = new AnimationClip[] {
                new AnimationClip(300, 200, 1.0, 1f, 0, AnimationClip.Easing.LINEAR),
                new AnimationClip(300, 200, 2, 1f, 500, AnimationClip.Easing.LINEAR),
                new AnimationClip(300, 200, 1.0, 1f, 1000, AnimationClip.Easing.LINEAR)
        };


        jsc.addText("Smooth animation!", "smoothText")
                .setFont("Arial")
                .setFontSize(20)
                .setPositionAndSize(300, 200)
                .observeEvent(JScreen.OBSERVEEVENTS.onClick)
                .executeEvent(JScreen.EVENTS.animation(clips, "smoothText", 3)); // 3回ループ


    }
}
