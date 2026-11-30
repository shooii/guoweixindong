package defpackage;

import com.google.common.collect.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fm0 implements wp4 {
    public static final co3 c = co3.natural().onResultOf(new em0());
    public final p a;
    public final long[] b;

    /* JADX WARN: Code duplicated, block: B:24:0x00ae  */
    public fm0(List list) {
        if (list.size() == 1) {
            dm0 dm0Var = (dm0) hd2.h(list);
            long jG = g(dm0Var.b);
            long j = dm0Var.c;
            p pVar = dm0Var.a;
            if (j == -9223372036854775807L) {
                this.a = p.of(pVar);
                this.b = new long[]{jG};
                return;
            } else {
                this.a = p.of(pVar, p.of());
                this.b = new long[]{jG, dm0Var.c + jG};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        p pVarSortedCopyOf = p.sortedCopyOf(c, list);
        int i = 0;
        for (int i2 = 0; i2 < pVarSortedCopyOf.size(); i2++) {
            dm0 dm0Var2 = (dm0) pVarSortedCopyOf.get(i2);
            long jG2 = g(dm0Var2.b);
            long j2 = dm0Var2.c + jG2;
            if (i != 0) {
                int i3 = i - 1;
                long j3 = this.b[i3];
                if (j3 < jG2) {
                    this.b[i] = jG2;
                    arrayList.add(dm0Var2.a);
                    i++;
                } else if (j3 == jG2 && ((p) arrayList.get(i3)).isEmpty()) {
                    arrayList.set(i3, dm0Var2.a);
                } else {
                    nn2.h("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.b[i3] = jG2;
                    arrayList.set(i3, dm0Var2.a);
                }
            } else {
                this.b[i] = jG2;
                arrayList.add(dm0Var2.a);
                i++;
            }
            if (dm0Var2.c != -9223372036854775807L) {
                this.b[i] = j2;
                arrayList.add(p.of());
                i++;
            }
        }
        this.a = p.copyOf(arrayList);
    }

    public static /* synthetic */ Comparable e(dm0 dm0Var) {
        return Long.valueOf(g(dm0Var.b));
    }

    public static long g(long j) {
        if (j == -9223372036854775807L) {
            return 0L;
        }
        return j;
    }

    @Override // defpackage.wp4
    public int a(long j) {
        int iD = f85.d(this.b, j, false, false);
        if (iD < this.a.size()) {
            return iD;
        }
        return -1;
    }

    @Override // defpackage.wp4
    public /* bridge */ /* synthetic */ List b(long j) {
        return f(j);
    }

    @Override // defpackage.wp4
    public long c(int i) {
        fw3.d(i < this.a.size());
        return this.b[i];
    }

    @Override // defpackage.wp4
    public int d() {
        return this.a.size();
    }

    public p f(long j) {
        int iG = f85.g(this.b, j, true, false);
        return iG == -1 ? p.of() : (p) this.a.get(iG);
    }
}
