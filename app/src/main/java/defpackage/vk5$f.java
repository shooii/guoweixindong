package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class vk5$f {
    public final String a;
    public final long[] b;
    public boolean c;
    public vk5$d d;
    public long e;
    public final /* synthetic */ vk5 f;

    public vk5$f(vk5 vk5Var, String str) {
        this.f = vk5Var;
        this.a = str;
        this.b = new long[vk5.h0(vk5Var)];
    }

    public static /* synthetic */ long a(vk5$f vk5_f, long j) {
        vk5_f.e = j;
        return j;
    }

    public static /* synthetic */ vk5$d b(vk5$f vk5_f, vk5$d vk5_d) {
        vk5_f.d = vk5_d;
        return vk5_d;
    }

    public static IOException d(String[] strArr) throws IOException {
        throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
    }

    public static /* synthetic */ void f(vk5$f vk5_f, String[] strArr) throws IOException {
        if (strArr.length != vk5.h0(vk5_f.f)) {
            throw d(strArr);
        }
        for (int i = 0; i < strArr.length; i++) {
            try {
                vk5_f.b[i] = Long.parseLong(strArr[i]);
            } catch (NumberFormatException unused) {
                throw d(strArr);
            }
        }
    }

    public static /* synthetic */ boolean g(vk5$f vk5_f) {
        vk5_f.c = true;
        return true;
    }

    public static /* synthetic */ vk5$d h(vk5$f vk5_f) {
        return vk5_f.d;
    }

    public static /* synthetic */ long[] j(vk5$f vk5_f) {
        return vk5_f.b;
    }

    public static /* synthetic */ String k(vk5$f vk5_f) {
        return vk5_f.a;
    }

    public static /* synthetic */ boolean l(vk5$f vk5_f) {
        return vk5_f.c;
    }

    public static /* synthetic */ long m(vk5$f vk5_f) {
        return vk5_f.e;
    }

    public final File c(int i) {
        return new File(vk5.j0(this.f), this.a + "." + i);
    }

    public final String e() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.b) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }

    public final File i(int i) {
        return new File(vk5.j0(this.f), this.a + "." + i + ".tmp");
    }

    public /* synthetic */ vk5$f(vk5 vk5Var, String str, byte b) {
        this(vk5Var, str);
    }
}
