package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i21$d {
    public final String a;
    public final long[] b;
    public File[] c;
    public File[] d;
    public boolean e;
    public i21$c f;
    public long g;
    public final /* synthetic */ i21 h;

    public i21$d(i21 i21Var, String str) {
        this.h = i21Var;
        this.a = str;
        this.b = new long[i21.b(i21Var)];
        this.c = new File[i21.b(i21Var)];
        this.d = new File[i21.b(i21Var)];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < i21.b(i21Var); i++) {
            sb.append(i);
            this.c[i] = new File(i21.i(i21Var), sb.toString());
            sb.append(".tmp");
            this.d[i] = new File(i21.i(i21Var), sb.toString());
            sb.setLength(length);
        }
    }

    public static /* synthetic */ long[] a(i21$d i21_d) {
        return i21_d.b;
    }

    public static /* synthetic */ String b(i21$d i21_d) {
        return i21_d.a;
    }

    public static /* synthetic */ long c(i21$d i21_d) {
        return i21_d.g;
    }

    public static /* synthetic */ long d(i21$d i21_d, long j) {
        i21_d.g = j;
        return j;
    }

    public static /* synthetic */ boolean e(i21$d i21_d) {
        return i21_d.e;
    }

    public static /* synthetic */ boolean f(i21$d i21_d, boolean z) {
        i21_d.e = z;
        return z;
    }

    public static /* synthetic */ i21$c g(i21$d i21_d) {
        return i21_d.f;
    }

    public static /* synthetic */ i21$c h(i21$d i21_d, i21$c i21_c) {
        i21_d.f = i21_c;
        return i21_c;
    }

    public static /* synthetic */ void i(i21$d i21_d, String[] strArr) {
        i21_d.n(strArr);
    }

    public File j(int i) {
        return this.c[i];
    }

    public File k(int i) {
        return this.d[i];
    }

    public String l() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.b) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }

    public final IOException m(String[] strArr) throws IOException {
        throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
    }

    public final void n(String[] strArr) throws IOException {
        if (strArr.length != i21.b(this.h)) {
            throw m(strArr);
        }
        for (int i = 0; i < strArr.length; i++) {
            try {
                this.b[i] = Long.parseLong(strArr[i]);
            } catch (NumberFormatException unused) {
                throw m(strArr);
            }
        }
    }

    public /* synthetic */ i21$d(i21 i21Var, String str, i21$a i21_a) {
        this(i21Var, str);
    }
}
