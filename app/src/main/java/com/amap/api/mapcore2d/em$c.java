package com.amap.api.mapcore2d;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class em$c {
    final /* synthetic */ em a;
    private final String b;
    private final long[] c;
    private boolean d;
    private em$a e;
    private long f;

    private em$c(em emVar, String str) {
        this.a = emVar;
        this.b = str;
        this.c = new long[em.e(emVar)];
    }

    private void a(String[] strArr) throws IOException {
        if (strArr.length != em.e(this.a)) {
            throw b(strArr);
        }
        for (int i = 0; i < strArr.length; i++) {
            try {
                this.c[i] = Long.parseLong(strArr[i]);
            } catch (NumberFormatException unused) {
                throw b(strArr);
            }
        }
    }

    public static /* synthetic */ String c(em$c em_c) {
        return em_c.b;
    }

    public static /* synthetic */ boolean d(em$c em_c) {
        return em_c.d;
    }

    public static /* synthetic */ long e(em$c em_c) {
        return em_c.f;
    }

    public File b(int i) {
        return new File(em.f(this.a), this.b + "." + i + ".tmp");
    }

    public /* synthetic */ em$c(em emVar, String str, em$1 em_1) {
        this(emVar, str);
    }

    public static /* synthetic */ em$a a(em$c em_c) {
        return em_c.e;
    }

    public static /* synthetic */ em$a a(em$c em_c, em$a em_a) {
        em_c.e = em_a;
        return em_a;
    }

    public static /* synthetic */ void a(em$c em_c, String[] strArr) throws IOException {
        em_c.a(strArr);
    }

    private IOException b(String[] strArr) throws IOException {
        throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
    }

    public static /* synthetic */ boolean a(em$c em_c, boolean z) {
        em_c.d = z;
        return z;
    }

    public static /* synthetic */ long[] b(em$c em_c) {
        return em_c.c;
    }

    public String a() throws IOException {
        StringBuilder sb = new StringBuilder();
        for (long j : this.c) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }

    public static /* synthetic */ long a(em$c em_c, long j) {
        em_c.f = j;
        return j;
    }

    public File a(int i) {
        return new File(em.f(this.a), this.b + "." + i);
    }
}
