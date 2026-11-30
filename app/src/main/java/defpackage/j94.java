package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j94 {
    public static int h;
    public ug5 c;
    public ug5 d;
    public int f;
    public int g;
    public int a = 0;
    public boolean b = false;
    public ArrayList e = new ArrayList();

    public j94(ug5 ug5Var, int i) {
        this.c = null;
        this.d = null;
        int i2 = h;
        this.f = i2;
        h = i2 + 1;
        this.c = ug5Var;
        this.d = ug5Var;
        this.g = i;
    }

    public void a(ug5 ug5Var) {
        this.e.add(ug5Var);
        this.d = ug5Var;
    }

    public long b(wi0 wi0Var, int i) {
        ug5 ug5Var = this.c;
        if (ug5Var instanceof n90) {
            if (((n90) ug5Var).f != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(ug5Var instanceof x32)) {
                return 0L;
            }
        } else if (!(ug5Var instanceof f95)) {
            return 0L;
        }
        qx0 qx0Var = (i == 0 ? wi0Var.e : wi0Var.f).h;
        qx0 qx0Var2 = (i == 0 ? wi0Var.e : wi0Var.f).i;
        boolean zContains = ug5Var.h.l.contains(qx0Var);
        boolean zContains2 = this.c.i.l.contains(qx0Var2);
        long j = this.c.j();
        if (!zContains || !zContains2) {
            if (zContains) {
                qx0 qx0Var3 = this.c.h;
                return Math.max(d(qx0Var3, qx0Var3.f), ((long) this.c.h.f) + j);
            }
            ug5 ug5Var2 = this.c;
            if (!zContains2) {
                return (((long) ug5Var2.h.f) + ug5Var2.j()) - ((long) this.c.i.f);
            }
            qx0 qx0Var4 = ug5Var2.i;
            return Math.max(-c(qx0Var4, qx0Var4.f), ((long) (-this.c.i.f)) + j);
        }
        long jD = d(this.c.h, 0L);
        long jC = c(this.c.i, 0L);
        long j2 = jD - j;
        ug5 ug5Var3 = this.c;
        int i2 = ug5Var3.i.f;
        if (j2 >= (-i2)) {
            j2 += (long) i2;
        }
        int i3 = ug5Var3.h.f;
        long j3 = ((-jC) - j) - ((long) i3);
        if (j3 >= i3) {
            j3 -= (long) i3;
        }
        float fO = ug5Var3.b.o(i);
        float f = fO > BitmapDescriptorFactory.HUE_RED ? (long) ((j3 / fO) + (j2 / (1.0f - fO))) : 0L;
        long j4 = ((long) ((f * fO) + 0.5f)) + j + ((long) ((f * (1.0f - fO)) + 0.5f));
        ug5 ug5Var4 = this.c;
        return (((long) ug5Var4.h.f) + j4) - ((long) ug5Var4.i.f);
    }

    public final long c(qx0 qx0Var, long j) {
        ug5 ug5Var = qx0Var.d;
        if (ug5Var instanceof r02) {
            return j;
        }
        int size = qx0Var.k.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            mx0 mx0Var = (mx0) qx0Var.k.get(i);
            if (mx0Var instanceof qx0) {
                qx0 qx0Var2 = (qx0) mx0Var;
                if (qx0Var2.d != ug5Var) {
                    jMin = Math.min(jMin, c(qx0Var2, ((long) qx0Var2.f) + j));
                }
            }
        }
        if (qx0Var != ug5Var.i) {
            return jMin;
        }
        long j2 = j - ug5Var.j();
        return Math.min(Math.min(jMin, c(ug5Var.h, j2)), j2 - ((long) ug5Var.h.f));
    }

    public final long d(qx0 qx0Var, long j) {
        ug5 ug5Var = qx0Var.d;
        if (ug5Var instanceof r02) {
            return j;
        }
        int size = qx0Var.k.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            mx0 mx0Var = (mx0) qx0Var.k.get(i);
            if (mx0Var instanceof qx0) {
                qx0 qx0Var2 = (qx0) mx0Var;
                if (qx0Var2.d != ug5Var) {
                    jMax = Math.max(jMax, d(qx0Var2, ((long) qx0Var2.f) + j));
                }
            }
        }
        if (qx0Var != ug5Var.h) {
            return jMax;
        }
        long j2 = j + ug5Var.j();
        return Math.max(Math.max(jMax, d(ug5Var.i, j2)), j2 - ((long) ug5Var.i.f));
    }
}
