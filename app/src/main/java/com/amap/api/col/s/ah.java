package com.amap.api.col.s;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
final class ah {
    private static volatile boolean a = false;

    public static synchronized void a() {
        if (!a) {
            ai.a().a("regeo", new ak("/geocode/regeo"));
            ai.a().a("placeAround", new ak("/place/around"));
            ai.a().a("placeText", new aj("/place/text"));
            ai.a().a("geo", new aj("/geocode/geo"));
            a = true;
        }
    }
}
