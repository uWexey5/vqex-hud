package com.veqxhud.hud;

import com.veqxhud.config.HudConfig;
import java.util.ArrayDeque;
import java.util.Deque;

public class CpsHud extends HudElement {
    private static final Deque<Long> leftClicks = new ArrayDeque<>();
    private static final Deque<Long> rightClicks = new ArrayDeque<>();

    public static void onLeftClick() {
        leftClicks.addLast(System.currentTimeMillis());
    }

    public static void onRightClick() {
        rightClicks.addLast(System.currentTimeMillis());
    }

    public static void tick() {
        long now = System.currentTimeMillis();
        while (!leftClicks.isEmpty() && now - leftClicks.peekFirst() > 1000L) {
            leftClicks.pollFirst();
        }
        while (!rightClicks.isEmpty() && now - rightClicks.peekFirst() > 1000L) {
            rightClicks.pollFirst();
        }
    }

    public static int getLeftCps() { return leftClicks.size(); }
    public static int getRightCps() { return rightClicks.size(); }

    @Override public int getX() { return HudConfig.cpsX; }
    @Override public void setX(int x) { HudConfig.cpsX = x; }
    @Override public int getY() { return HudConfig.cpsY; }
    @Override public void setY(int y) { HudConfig.cpsY = y; }
    @Override public int getWidth() { return 78; }
    @Override public int getHeight() { return 14; }
    @Override public boolean isEnabled() { return HudConfig.cpsEnabled; }
    @Override public String getText() { return "CPS: " + getLeftCps() + " | " + getRightCps(); }
}
