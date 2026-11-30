package defpackage;

import net.bitdynamic.bitdynamicapp.MyApplication;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class ol3 {
    public static boolean a() {
        return MyApplication.d.getBoolean("faceGuide", false);
    }

    public static boolean b() {
        return MyApplication.d.getBoolean("interpretationGuide", false);
    }

    public static void c(boolean z) {
        MyApplication.d.edit().putBoolean("faceGuide", z).apply();
    }

    public static void d(boolean z) {
        MyApplication.d.edit().putBoolean("interpretationGuide", z).apply();
    }
}
