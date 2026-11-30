package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class co {
    private static byte[] a = dq.a;
    private static byte[] b = dq.b;
    private static int c = 6;

    public static byte[] a(byte[] bArr) {
        try {
            return cv.b(a, bArr, b);
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    public static byte[] b(byte[] bArr) {
        try {
            return cv.a(a, bArr, b);
        } catch (Exception unused) {
            return new byte[0];
        }
    }
}
