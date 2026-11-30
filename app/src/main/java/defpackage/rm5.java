package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class rm5 {
    public xn5 a;
    public xn5 b;
    public go5 c;
    public rm5$a d = new rm5$a();
    public final List e = new ArrayList(3);

    public final rm5$a a(go5 go5Var, boolean z, byte b, String str, List list) {
        rm5$a rm5_a = this.d;
        if (z) {
            rm5_a.a();
            return null;
        }
        rm5_a.b(b, str, list);
        if (this.d.c == null) {
            return null;
        }
        if (this.c != null && !d(go5Var) && rm5$a.c(this.d.d, this.a) && rm5$a.c(this.d.e, this.b)) {
            return null;
        }
        rm5$a rm5_a2 = this.d;
        this.a = rm5_a2.d;
        this.b = rm5_a2.e;
        this.c = go5Var;
        tn5.c(rm5_a2.f);
        b(this.d);
        return this.d;
    }

    public final void b(rm5$a rm5_a) {
        synchronized (this.e) {
            try {
                for (xn5 xn5Var : rm5_a.f) {
                    if (xn5Var != null && xn5Var.h) {
                        xn5 xn5VarA = xn5Var.a();
                        xn5VarA.e = SystemClock.elapsedRealtime();
                        c(xn5VarA);
                    }
                }
                this.d.g.clear();
                this.d.g.addAll(this.e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(xn5 xn5Var) {
        if (xn5Var == null) {
            return;
        }
        int size = this.e.size();
        if (size != 0) {
            int i = -1;
            long jMin = Long.MAX_VALUE;
            int i2 = 0;
            int i3 = -1;
            while (true) {
                if (i2 >= size) {
                    i = i3;
                    break;
                }
                xn5 xn5Var2 = (xn5) this.e.get(i2);
                if (xn5Var.equals(xn5Var2)) {
                    int i4 = xn5Var.c;
                    if (i4 == xn5Var2.c) {
                        break;
                    }
                    xn5Var2.e = i4;
                    xn5Var2.c = i4;
                    break;
                }
                jMin = Math.min(jMin, xn5Var2.e);
                if (jMin == xn5Var2.e) {
                    i3 = i2;
                }
                i2++;
            }
            if (i < 0) {
                return;
            }
            if (size >= 3) {
                if (xn5Var.e <= jMin || i >= size) {
                    return;
                } else {
                    this.e.remove(i);
                }
            }
        }
        this.e.add(xn5Var);
    }

    public final boolean d(go5 go5Var) {
        float f;
        float f2 = go5Var.g;
        if (f2 > 10.0f) {
            f = 2000.0f;
        } else {
            f = f2 > 2.0f ? 500.0f : 100.0f;
        }
        return go5Var.a(this.c) > ((double) f);
    }
}
