package defpackage;

import java.util.Iterator;
import java.util.Map$Entry;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y84 implements fs4, es4 {
    public static final TreeMap i = new TreeMap();
    public volatile String a;
    public final long[] b;
    public final double[] c;
    public final String[] d;
    public final byte[][] e;
    public final int[] f;
    public final int g;
    public int h;

    public y84(int i2) {
        this.g = i2;
        int i3 = i2 + 1;
        this.f = new int[i3];
        this.b = new long[i3];
        this.c = new double[i3];
        this.d = new String[i3];
        this.e = new byte[i3][];
    }

    public static y84 e(String str, int i2) {
        TreeMap treeMap = i;
        synchronized (treeMap) {
            try {
                Map$Entry map$EntryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i2));
                if (map$EntryCeilingEntry == null) {
                    y84 y84Var = new y84(i2);
                    y84Var.i(str, i2);
                    return y84Var;
                }
                treeMap.remove(map$EntryCeilingEntry.getKey());
                y84 y84Var2 = (y84) map$EntryCeilingEntry.getValue();
                y84Var2.i(str, i2);
                return y84Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void j() {
        TreeMap treeMap = i;
        if (treeMap.size() <= 15) {
            return;
        }
        int size = treeMap.size() - 10;
        Iterator it = treeMap.descendingKeySet().iterator();
        while (true) {
            int i2 = size - 1;
            if (size <= 0) {
                return;
            }
            it.next();
            it.remove();
            size = i2;
        }
    }

    @Override // defpackage.es4
    public void D(int i2, String str) {
        this.f[i2] = 4;
        this.d[i2] = str;
    }

    @Override // defpackage.es4
    public void H(int i2, long j) {
        this.f[i2] = 2;
        this.b[i2] = j;
    }

    @Override // defpackage.es4
    public void J(int i2, byte[] bArr) {
        this.f[i2] = 5;
        this.e[i2] = bArr;
    }

    @Override // defpackage.es4
    public void M(int i2) {
        this.f[i2] = 1;
    }

    @Override // defpackage.fs4
    public String a() {
        return this.a;
    }

    @Override // defpackage.fs4
    public void b(es4 es4Var) {
        for (int i2 = 1; i2 <= this.h; i2++) {
            int i3 = this.f[i2];
            if (i3 == 1) {
                es4Var.M(i2);
            } else if (i3 == 2) {
                es4Var.H(i2, this.b[i2]);
            } else if (i3 == 3) {
                es4Var.d(i2, this.c[i2]);
            } else if (i3 == 4) {
                es4Var.D(i2, this.d[i2]);
            } else if (i3 == 5) {
                es4Var.J(i2, this.e[i2]);
            }
        }
    }

    @Override // defpackage.es4
    public void d(int i2, double d) {
        this.f[i2] = 3;
        this.c[i2] = d;
    }

    public void i(String str, int i2) {
        this.a = str;
        this.h = i2;
    }

    public void k() {
        TreeMap treeMap = i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.g), this);
            j();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
