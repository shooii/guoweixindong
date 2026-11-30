package com.tencent.liteav.base.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a {
    protected static a a;
    private int b = 60;
    private int c = 70;
    private int d = 80;
    private int e = 50;
    private int f = 10;

    public static a a() {
        a aVar;
        a aVar2 = a;
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (a.class) {
            try {
                aVar = a;
                if (aVar == null) {
                    aVar = new a();
                    a = aVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }
}
