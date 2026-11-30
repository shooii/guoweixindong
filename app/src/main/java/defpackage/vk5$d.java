package defpackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class vk5$d {
    public final vk5$f a;
    public final boolean[] b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ vk5 e;

    public vk5$d(vk5 vk5Var, vk5$f vk5_f) {
        this.e = vk5Var;
        this.a = vk5_f;
        this.b = vk5$f.l(vk5_f) ? null : new boolean[vk5.h0(vk5Var)];
    }

    public static /* synthetic */ vk5$f a(vk5$d vk5_d) {
        return vk5_d.a;
    }

    public static /* synthetic */ boolean[] d(vk5$d vk5_d) {
        return vk5_d.b;
    }

    public static /* synthetic */ boolean f(vk5$d vk5_d) {
        vk5_d.c = true;
        return true;
    }

    public final OutputStream b() {
        FileOutputStream fileOutputStream;
        vk5$d$a vk5_d_a;
        int iH0 = vk5.h0(this.e);
        vk5 vk5Var = this.e;
        if (iH0 <= 0) {
            wk5.a("Expected index 0 to be greater than 0 and less than the maximum value count of ", vk5.h0(vk5Var));
            return null;
        }
        synchronized (vk5Var) {
            try {
                if (vk5$f.h(this.a) != this) {
                    throw new IllegalStateException();
                }
                if (!vk5$f.l(this.a)) {
                    this.b[0] = true;
                }
                File fileI = this.a.i(0);
                try {
                    fileOutputStream = new FileOutputStream(fileI);
                } catch (FileNotFoundException unused) {
                    vk5.j0(this.e).mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(fileI);
                    } catch (FileNotFoundException unused2) {
                        return vk5.f0();
                    }
                }
                vk5_d_a = new vk5$d$a(this, fileOutputStream, (byte) 0);
            } catch (Throwable th) {
                throw th;
            }
        }
        return vk5_d_a;
    }

    public final void c() {
        boolean z = this.c;
        vk5 vk5Var = this.e;
        if (z) {
            vk5.l(vk5Var, this, false);
            this.e.a0(vk5$f.k(this.a));
        } else {
            vk5.l(vk5Var, this, true);
        }
        this.d = true;
    }

    public final void e() {
        vk5.l(this.e, this, false);
    }

    public /* synthetic */ vk5$d(vk5 vk5Var, vk5$f vk5_f, byte b) {
        this(vk5Var, vk5_f);
    }
}
