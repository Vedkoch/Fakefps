package com.fakefps;

import java.util.concurrent.ThreadLocalRandom;

public enum FpsRange {
    LOW(1000, 1200),
    MEDIUM(1200, 1400),
    HIGH(1400, 1600);

    public final int min;
    public final int max;

    FpsRange(int min, int max) {
        this.min = min;
        this.max = max;
    }

    /** Random value from min to max, both included. */
    public int randomFps() {
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }

    public String label() {
        return min + " - " + max + " FPS";
    }
}
