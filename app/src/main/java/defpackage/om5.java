package defpackage;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class om5 extends nm5 {
    public om5() {
        super(2048);
    }

    public static void e(List list) {
        int i;
        int i2;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xn5 xn5Var = (xn5) it.next();
            if (xn5Var instanceof ao5) {
                ao5 ao5Var = (ao5) xn5Var;
                i = ao5Var.j;
                i2 = ao5Var.k;
            } else if (xn5Var instanceof bo5) {
                bo5 bo5Var = (bo5) xn5Var;
                i = bo5Var.j;
                i2 = bo5Var.k;
            } else if (xn5Var instanceof co5) {
                co5 co5Var = (co5) xn5Var;
                i = co5Var.j;
                i2 = co5Var.k;
            } else if (xn5Var instanceof yn5) {
                yn5 yn5Var = (yn5) xn5Var;
                i = yn5Var.k;
                i2 = yn5Var.l;
            }
            xn5Var.g = tn5.b(tn5.a(i, i2));
        }
    }

    public static void g(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ho5 ho5Var = (ho5) it.next();
            ho5Var.g = tn5.d(ho5Var.a);
        }
    }

    public final int b(long j, List list) {
        g(list);
        int size = list.size();
        if (size <= 0) {
            return -1;
        }
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            ho5 ho5Var = (ho5) list.get(i);
            int iB = this.a.b(ho5Var.b);
            long j2 = ho5Var.a;
            iArr[i] = on5.b(this.a, j2 == j && j2 != -1, j2, (short) ho5Var.c, iB, ho5Var.g, (short) ho5Var.d);
        }
        return nn5.b(this.a, nn5.c(this.a, iArr));
    }

    public final int c(rm5$a rm5_a) {
        int iA;
        int i;
        pm5 pm5Var;
        int i2;
        int i3;
        int i4;
        byte b;
        int iB;
        int iB2;
        byte b2;
        e(rm5_a.f);
        int size = rm5_a.f.size();
        int[] iArr = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            xn5 xn5Var = (xn5) rm5_a.f.get(i5);
            if (xn5Var instanceof ao5) {
                ao5 ao5Var = (ao5) xn5Var;
                boolean z = ao5Var.i;
                pm5 pm5Var2 = this.a;
                iB = !z ? in5.b(pm5Var2, ao5Var.j, ao5Var.k, ao5Var.c, ao5Var.l) : in5.c(pm5Var2, ao5Var.b(), ao5Var.c(), ao5Var.j, ao5Var.k, ao5Var.c, ao5Var.m, ao5Var.n, ao5Var.d, ao5Var.l);
                i4 = -1;
                b = 1;
            } else {
                if (xn5Var instanceof bo5) {
                    bo5 bo5Var = (bo5) xn5Var;
                    iB2 = jn5.b(this.a, bo5Var.b(), bo5Var.c(), bo5Var.j, bo5Var.k, bo5Var.l, bo5Var.c, bo5Var.m, bo5Var.d);
                    b2 = 3;
                } else if (xn5Var instanceof yn5) {
                    yn5 yn5Var = (yn5) xn5Var;
                    boolean z2 = yn5Var.i;
                    pm5 pm5Var3 = this.a;
                    int i6 = yn5Var.j;
                    int i7 = yn5Var.k;
                    int i8 = yn5Var.l;
                    int i9 = yn5Var.m;
                    int i10 = yn5Var.n;
                    int i11 = yn5Var.c;
                    iB = !z2 ? cn5.b(pm5Var3, i6, i7, i8, i9, i10, i11) : cn5.c(pm5Var3, i6, i7, i8, i9, i10, i11, yn5Var.d);
                    b = 2;
                    i4 = -1;
                } else if (xn5Var instanceof co5) {
                    co5 co5Var = (co5) xn5Var;
                    iB2 = mn5.b(this.a, co5Var.b(), co5Var.c(), co5Var.j, co5Var.k, co5Var.l, co5Var.c, co5Var.m, co5Var.d);
                    b2 = 4;
                } else {
                    i4 = -1;
                    b = 0;
                    iB = -1;
                }
                b = b2;
                iB = iB2;
                i4 = -1;
            }
            if (iB == i4) {
                return i4;
            }
            iArr[i5] = fn5.b(this.a, xn5Var.h ? (byte) 1 : (byte) 0, xn5Var.i ? (byte) 1 : (byte) 0, (short) xn5Var.g, b, iB);
        }
        int iB3 = this.a.b(rm5_a.b);
        int iC = dn5.c(this.a, iArr);
        int size2 = rm5_a.g.size();
        int[] iArr2 = new int[size2];
        for (int i12 = 0; i12 < size2; i12++) {
            xn5 xn5Var2 = (xn5) rm5_a.g.get(i12);
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - xn5Var2.e) / 1000;
            if (jElapsedRealtime > 32767 || jElapsedRealtime < 0) {
                jElapsedRealtime = 32767;
            }
            if (xn5Var2 instanceof ao5) {
                ao5 ao5Var2 = (ao5) xn5Var2;
                pm5Var = this.a;
                i2 = ao5Var2.j;
                i3 = ao5Var2.k;
            } else if (xn5Var2 instanceof bo5) {
                bo5 bo5Var2 = (bo5) xn5Var2;
                pm5Var = this.a;
                i2 = bo5Var2.j;
                i3 = bo5Var2.k;
            } else {
                if (xn5Var2 instanceof yn5) {
                    yn5 yn5Var2 = (yn5) xn5Var2;
                    iA = kn5.a(this.a, yn5Var2.j, yn5Var2.k, yn5Var2.l, (short) jElapsedRealtime);
                    i = 2;
                } else if (xn5Var2 instanceof co5) {
                    co5 co5Var2 = (co5) xn5Var2;
                    pm5Var = this.a;
                    i2 = co5Var2.j;
                    i3 = co5Var2.k;
                } else {
                    iA = 0;
                    i = 0;
                }
                iArr2[i12] = en5.b(this.a, (byte) i, iA);
            }
            iA = ln5.a(pm5Var, i2, i3, (short) jElapsedRealtime);
            i = 1;
            iArr2[i12] = en5.b(this.a, (byte) i, iA);
        }
        return dn5.b(this.a, iB3, rm5_a.a, iC, dn5.f(this.a, iArr2));
    }

    public final int d(go5 go5Var) {
        return hn5.b(this.a, go5Var.c, go5Var.k, (int) (go5Var.e * 1000000.0d), (int) (go5Var.d * 1000000.0d), (int) go5Var.f, (int) go5Var.i, (int) go5Var.g, (short) go5Var.h, go5Var.l);
    }

    public final byte[] f(go5 go5Var, rm5$a rm5_a, long j, List list) {
        List list2;
        super.a();
        try {
            int iD = d(go5Var);
            int iB = -1;
            int iC = (rm5_a == null || (list2 = rm5_a.f) == null || list2.size() <= 0) ? -1 : c(rm5_a);
            if (list != null && list.size() > 0) {
                iB = b(j, list);
            }
            wm5.a(this.a);
            wm5.b(this.a, iD);
            if (iC > 0) {
                wm5.e(this.a, iC);
            }
            if (iB > 0) {
                wm5.d(this.a, iB);
            }
            this.a.w(wm5.c(this.a));
            return this.a.z();
        } catch (Throwable th) {
            ko5.a(th);
            return null;
        }
    }
}
