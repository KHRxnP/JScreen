package org.lxnp.jscreen;

public class AnimationClip {
    public int posX, posY;
    public double scale;
    public float opacity;
    public int timeLine;
    public Easing easing;

    public enum Easing {
        LINEAR, EASE_IN, EASE_OUT, EASE_IN_OUT
    }

    public AnimationClip(int posX, int posY, double scale, float opacity, int timeLine, Easing easing) {
        this.posX = posX;
        this.posY = posY;
        this.scale = scale;
        this.opacity = opacity;
        this.timeLine = timeLine;
        this.easing = easing;
    }

    public static double easingValue(double t, Easing easing) {
        return switch (easing) {
            case LINEAR -> t;
            case EASE_IN -> t * t;
            case EASE_OUT -> t * (2 - t);
            case EASE_IN_OUT -> (t < 0.5) ? 2 * t * t : -1 + (4 - 2 * t) * t;
        };
    }
}
