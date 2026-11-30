package com.amap.api.col.s;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dd$c {
    final /* synthetic */ dd a;
    private final String b;
    private final long[] c;
    private boolean d;
    private dd$a e;
    private long f;

    private dd$c(dd ddVar, String str) {
        this.a = ddVar;
        this.b = str;
        this.c = new long[dd.f(ddVar)];
    }

    public static /* synthetic */ void a(dd$c dd_c, String[] strArr) throws IOException {
        if (strArr.length != dd.f(dd_c.a)) {
            throw a(strArr);
        }
        for (int i = 0; i < strArr.length; i++) {
            try {
                dd_c.c[i] = Long.parseLong(strArr[i]);
            } catch (NumberFormatException unused) {
                throw a(strArr);
            }
        }
    }

    public static /* synthetic */ long[] c(dd$c dd_c) {
        return dd_c.c;
    }

    public static /* synthetic */ String d(dd$c dd_c) {
        return dd_c.b;
    }

    public static /* synthetic */ boolean e(dd$c dd_c) {
        return dd_c.d;
    }

    public static /* synthetic */ long f(dd$c dd_c) {
        return dd_c.f;
    }

    public final File b(int i) {
        return new File(dd.g(this.a), this.b + "." + i + ".tmp");
    }

    public /* synthetic */ dd$c(dd ddVar, String str, byte b) {
        this(ddVar, str);
    }

    public static /* synthetic */ dd$a a(dd$c dd_c, dd$a dd_a) {
        dd_c.e = dd_a;
        return dd_a;
    }

    public static /* synthetic */ boolean a(dd$c dd_c) {
        dd_c.d = true;
        return true;
    }

    public static /* synthetic */ dd$a b(dd$c dd_c) {
        return dd_c.e;
    }

    public final String a() throws IOException {
        StringBuilder sb = new StringBuilder();
        for (long j : this.c) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }

    private static IOException a(String[] strArr) throws IOException {
        throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
    }

    public final File a(int i) {
        return new File(dd.g(this.a), this.b + "." + i);
    }

    public static /* synthetic */ long a(dd$c dd_c, long j) {
        dd_c.f = j;
        return j;
    }
}
