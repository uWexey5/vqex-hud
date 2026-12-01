package com.veqxhud.config;

public class HudConfig {
    // Menü ve HUD durumları
    public static boolean fpsEnabled = true;
    public static boolean cpsEnabled = true;
    public static boolean viewModelEnabled = true;
    public static boolean aspectRatioEnabled = false;

    // Sürükle-bırak koordinatları
    public static int fpsX = 10;
    public static int fpsY = 10;
    public static int cpsX = 10;
    public static int cpsY = 26;

    // ViewModel Scale ayarları (1.0f = varsayılan boyut)
    public static float handScale = 1.0f;
    public static float itemScale = 1.0f;
    public static float posX = 0.0f;
    public static float posY = 0.0f;
    public static float posZ = 0.0f;

    // Aspect Ratio ayarı (varsayılan 16:9)
    public static float aspectRatio = 16.0f / 9.0f;
    public static String aspectLabel = "16:9";

    public static void load() {
    }

    public static void save() {
    }
}
