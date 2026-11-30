package defpackage;

import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fx2 implements cm0 {
    public static final co3 b = co3.natural().onResultOf(new dx2()).compound(co3.natural().reverse().onResultOf(new ex2()));
    public final List a = new ArrayList();

    public static /* synthetic */ Long f(dm0 dm0Var) {
        return Long.valueOf(dm0Var.c);
    }

    public static /* synthetic */ Long g(dm0 dm0Var) {
        return Long.valueOf(dm0Var.b);
    }

    @Override // defpackage.cm0
    public boolean a(dm0 dm0Var, long j) {
        fw3.d(dm0Var.b != -9223372036854775807L);
        fw3.d(dm0Var.c != -9223372036854775807L);
        boolean z = dm0Var.b <= j && j < dm0Var.d;
        for (int size = this.a.size() - 1; size >= 0; size--) {
            if (dm0Var.b >= ((dm0) this.a.get(size)).b) {
                this.a.add(size + 1, dm0Var);
                return z;
            }
        }
        this.a.add(0, dm0Var);
        return z;
    }

    @Override // defpackage.cm0
    public p b(long j) {
        if (!this.a.isEmpty()) {
            if (j >= ((dm0) this.a.get(0)).b) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.a.size(); i++) {
                    dm0 dm0Var = (dm0) this.a.get(i);
                    if (j >= dm0Var.b && j < dm0Var.d) {
                        arrayList.add(dm0Var);
                    }
                    if (j < dm0Var.b) {
                        break;
                    }
                }
                p pVarSortedCopyOf = p.sortedCopyOf(b, arrayList);
                p$a p_aBuilder = p.builder();
                for (int i2 = 0; i2 < pVarSortedCopyOf.size(); i2++) {
                    p_aBuilder.l(((dm0) pVarSortedCopyOf.get(i2)).a);
                }
                return p_aBuilder.n();
            }
        }
        return p.of();
    }

    @Override // defpackage.cm0
    public long c(long j) {
        if (this.a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((dm0) this.a.get(0)).b) {
            return -9223372036854775807L;
        }
        long jMax = ((dm0) this.a.get(0)).b;
        for (int i = 0; i < this.a.size(); i++) {
            long j2 = ((dm0) this.a.get(i)).b;
            long j3 = ((dm0) this.a.get(i)).d;
            if (j3 > j) {
                if (j2 > j) {
                    break;
                }
                jMax = Math.max(jMax, j2);
            } else {
                jMax = Math.max(jMax, j3);
            }
        }
        return jMax;
    }

    @Override // defpackage.cm0
    public void clear() {
        this.a.clear();
    }

    @Override // defpackage.cm0
    public long d(long j) {
        long jMin = -9223372036854775807L;
        for (int i = 0; i < this.a.size(); i++) {
            long j2 = ((dm0) this.a.get(i)).b;
            long j3 = ((dm0) this.a.get(i)).d;
            if (j < j2) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j2);
                    break;
                }
                jMin = j2;
                break;
            }
            if (j < j3) {
                jMin = jMin == -9223372036854775807L ? j3 : Math.min(jMin, j3);
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.cm0
    public void e(long j) {
        int i = 0;
        while (i < this.a.size()) {
            long j2 = ((dm0) this.a.get(i)).b;
            if (j > j2 && j > ((dm0) this.a.get(i)).d) {
                this.a.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
