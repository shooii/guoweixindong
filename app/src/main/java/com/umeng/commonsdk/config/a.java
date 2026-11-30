package com.umeng.commonsdk.config;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a {
    public static boolean a(long j, int i) {
        return i >= 0 && i <= 63 && (j & (1 << i)) != 0;
    }

    public static long b(long j, int i) {
        return (i < 0 || i > 63) ? j : j | (1 << i);
    }

    public static long c(long j, int i) {
        return (i < 0 || i > 63) ? j : j & (~(1 << i));
    }

    public static int b(int i, int i2) {
        return i | (1 << i2);
    }

    public static int c(int i, int i2) {
        return i & (~(1 << i2));
    }

    public static boolean a(int i, int i2) {
        return i2 >= 0 && i2 <= 31 && (i & (1 << i2)) != 0;
    }
}
