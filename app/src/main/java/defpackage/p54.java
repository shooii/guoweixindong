package defpackage;

import com.google.common.collect.p;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p54 implements cm0 {
    public final ArrayList a = new ArrayList();

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // defpackage.cm0
    public boolean a(dm0 dm0Var, long j) {
        boolean z;
        fw3.d(dm0Var.b != -9223372036854775807L);
        if (dm0Var.b <= j) {
            long j2 = dm0Var.d;
            if (j2 == -9223372036854775807L || j < j2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        for (int size = this.a.size() - 1; size >= 0; size--) {
            long j3 = dm0Var.b;
            long j4 = ((dm0) this.a.get(size)).b;
            ArrayList arrayList = this.a;
            if (j3 >= j4) {
                arrayList.add(size + 1, dm0Var);
                return z;
            }
            if (((dm0) arrayList.get(size)).b <= j) {
                z = false;
            }
        }
        this.a.add(0, dm0Var);
        return z;
    }

    @Override // defpackage.cm0
    public p b(long j) {
        int iF = f(j);
        if (iF == 0) {
            return p.of();
        }
        dm0 dm0Var = (dm0) this.a.get(iF - 1);
        long j2 = dm0Var.d;
        return (j2 == -9223372036854775807L || j < j2) ? dm0Var.a : p.of();
    }

    @Override // defpackage.cm0
    public long c(long j) {
        if (this.a.isEmpty() || j < ((dm0) this.a.get(0)).b) {
            return -9223372036854775807L;
        }
        int i = 1;
        while (true) {
            int size = this.a.size();
            ArrayList arrayList = this.a;
            if (i >= size) {
                dm0 dm0Var = (dm0) hd2.f(arrayList);
                long j2 = dm0Var.d;
                return (j2 == -9223372036854775807L || j < j2) ? dm0Var.b : j2;
            }
            long j3 = ((dm0) arrayList.get(i)).b;
            if (j == j3) {
                return j3;
            }
            if (j < j3) {
                dm0 dm0Var2 = (dm0) this.a.get(i - 1);
                long j4 = dm0Var2.d;
                return (j4 == -9223372036854775807L || j4 > j) ? dm0Var2.b : j4;
            }
            i++;
        }
    }

    @Override // defpackage.cm0
    public void clear() {
        this.a.clear();
    }

    @Override // defpackage.cm0
    public long d(long j) {
        if (this.a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((dm0) this.a.get(0)).b) {
            return ((dm0) this.a.get(0)).b;
        }
        int i = 1;
        while (true) {
            int size = this.a.size();
            ArrayList arrayList = this.a;
            if (i >= size) {
                long j2 = ((dm0) hd2.f(arrayList)).d;
                if (j2 == -9223372036854775807L || j >= j2) {
                    return Long.MIN_VALUE;
                }
                return j2;
            }
            dm0 dm0Var = (dm0) arrayList.get(i);
            if (j < dm0Var.b) {
                long j3 = ((dm0) this.a.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= dm0Var.b) ? dm0Var.b : j3;
            }
            i++;
        }
    }

    @Override // defpackage.cm0
    public void e(long j) {
        int iF = f(j);
        if (iF == 0) {
            return;
        }
        long j2 = ((dm0) this.a.get(iF - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            iF--;
        }
        this.a.subList(0, iF).clear();
    }

    public final int f(long j) {
        int i = 0;
        while (true) {
            int size = this.a.size();
            ArrayList arrayList = this.a;
            if (i >= size) {
                return arrayList.size();
            }
            if (j < ((dm0) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }
}
