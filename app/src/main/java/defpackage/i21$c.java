package defpackage;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i21$c {
    public final i21$d a;
    public final boolean[] b;
    public boolean c;
    public final /* synthetic */ i21 d;

    public i21$c(i21 i21Var, i21$d i21_d) {
        this.d = i21Var;
        this.a = i21_d;
        this.b = i21$d.e(i21_d) ? null : new boolean[i21.b(i21Var)];
    }

    public static /* synthetic */ i21$d c(i21$c i21_c) {
        return i21_c.a;
    }

    public static /* synthetic */ boolean[] d(i21$c i21_c) {
        return i21_c.b;
    }

    public void a() {
        i21.j(this.d, this, false);
    }

    public void b() {
        if (this.c) {
            return;
        }
        try {
            a();
        } catch (IOException unused) {
        }
    }

    public void e() {
        i21.j(this.d, this, true);
        this.c = true;
    }

    public File f(int i) {
        File fileK;
        synchronized (this.d) {
            try {
                if (i21$d.g(this.a) != this) {
                    throw new IllegalStateException();
                }
                if (!i21$d.e(this.a)) {
                    this.b[i] = true;
                }
                fileK = this.a.k(i);
                i21.i(this.d).mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileK;
    }

    public /* synthetic */ i21$c(i21 i21Var, i21$d i21_d, i21$a i21_a) {
        this(i21Var, i21_d);
    }
}
