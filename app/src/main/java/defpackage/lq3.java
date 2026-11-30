package defpackage;

import net.bitdynamic.bitdynamicapp.MyApplication;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class lq3 {
    public static boolean a() {
        return MyApplication.d.getBoolean("audio_denied", false);
    }

    public static boolean b() {
        return MyApplication.d.getBoolean("bluetooth_denied", false);
    }

    public static boolean c() {
        return MyApplication.d.getBoolean("camera_denied", false);
    }

    public static boolean d() {
        return MyApplication.d.getBoolean("location_denied", false);
    }

    public static boolean e() {
        return MyApplication.d.getBoolean("screen_capture_display", false);
    }

    public static void f(boolean z) {
        MyApplication.d.edit().putBoolean("screen_capture_display", z).apply();
    }

    public static void g(boolean z) {
        MyApplication.d.edit().putBoolean("audio_denied", z).apply();
    }

    public static void h(boolean z) {
        MyApplication.d.edit().putBoolean("bluetooth_denied", z).apply();
    }

    public static void i(boolean z) {
        MyApplication.d.edit().putBoolean("camera_denied", z).apply();
    }

    public static void j(boolean z) {
        MyApplication.d.edit().putBoolean("location_denied", z).apply();
    }
}
