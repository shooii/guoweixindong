package defpackage;

import android.os.SystemClock;
import android.util.LongSparseArray;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sn5 {
    public static volatile sn5 g;
    public static Object h = new Object();
    public Object e = new Object();
    public Object f = new Object();
    public LongSparseArray a = new LongSparseArray();
    public LongSparseArray b = new LongSparseArray();
    public LongSparseArray c = new LongSparseArray();
    public LongSparseArray d = new LongSparseArray();

    public static sn5 a() {
        if (g == null) {
            synchronized (h) {
                try {
                    if (g == null) {
                        g = new sn5();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return g;
    }

    public static short c(LongSparseArray longSparseArray, long j) {
        synchronized (longSparseArray) {
            try {
                sn5$a sn5_a = (sn5$a) longSparseArray.get(j);
                if (sn5_a == null) {
                    return (short) 0;
                }
                short sMax = (short) Math.max(1L, Math.min(32767L, (f() - sn5_a.b) / 1000));
                if (!sn5_a.c) {
                    sMax = (short) (-sMax);
                }
                return sMax;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void e(List list, LongSparseArray longSparseArray, LongSparseArray longSparseArray2) {
        long jF = f();
        int size = longSparseArray.size();
        Iterator it = list.iterator();
        if (size == 0) {
            while (it.hasNext()) {
                rn5 rn5Var = (rn5) it.next();
                sn5$a sn5_a = new sn5$a((byte) 0);
                sn5_a.a = rn5Var.b();
                sn5_a.b = jF;
                sn5_a.c = false;
                longSparseArray2.put(rn5Var.a(), sn5_a);
            }
            return;
        }
        while (it.hasNext()) {
            rn5 rn5Var2 = (rn5) it.next();
            long jA = rn5Var2.a();
            sn5$a sn5_a2 = (sn5$a) longSparseArray.get(jA);
            if (sn5_a2 == null) {
                sn5_a2 = new sn5$a((byte) 0);
            } else {
                if (sn5_a2.a != rn5Var2.b()) {
                }
                longSparseArray2.put(jA, sn5_a2);
            }
            sn5_a2.a = rn5Var2.b();
            sn5_a2.b = jF;
            sn5_a2.c = true;
            longSparseArray2.put(jA, sn5_a2);
        }
    }

    public static long f() {
        return SystemClock.elapsedRealtime();
    }

    public final short b(long j) {
        return c(this.a, j);
    }

    public final void d(List list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.e) {
            e(list, this.a, this.b);
            LongSparseArray longSparseArray = this.a;
            this.a = this.b;
            this.b = longSparseArray;
            longSparseArray.clear();
        }
    }

    public final short g(long j) {
        return c(this.c, j);
    }

    public final void h(List list) {
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.f) {
            e(list, this.c, this.d);
            LongSparseArray longSparseArray = this.c;
            this.c = this.d;
            this.d = longSparseArray;
            longSparseArray.clear();
        }
    }
}
