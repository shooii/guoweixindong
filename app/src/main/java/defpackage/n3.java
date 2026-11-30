package defpackage;

import com.google.common.collect.b0;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class n3 extends io {
    public final xm i;
    public final long j;
    public final long k;
    public final long l;
    public final int m;
    public final int n;
    public final float o;
    public final float p;
    public final p q;
    public final jc0 r;
    public float s;
    public int t;
    public int u;
    public long v;
    public long w;

    public n3(d25 d25Var, int[] iArr, int i, xm xmVar, long j, long j2, long j3, int i2, int i3, float f, float f2, List list, jc0 jc0Var) {
        long j4;
        super(d25Var, iArr, i);
        if (j3 < j) {
            nn2.h("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j4 = j;
        } else {
            j4 = j3;
        }
        this.i = xmVar;
        this.j = j * 1000;
        this.k = j2 * 1000;
        this.l = j4 * 1000;
        this.m = i2;
        this.n = i3;
        this.o = f;
        this.p = f2;
        this.q = p.copyOf(list);
        this.r = jc0Var;
        this.s = 1.0f;
        this.u = 0;
        this.v = -9223372036854775807L;
        this.w = -2147483647L;
    }

    public static /* synthetic */ p n(xc1$a[] xc1_aArr) {
        return p(xc1_aArr);
    }

    public static void o(List list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            p$a p_a = (p$a) list.get(i);
            if (p_a != null) {
                p_a.j(new n3$a(j, jArr[i]));
            }
        }
    }

    public static p p(xc1$a[] xc1_aArr) {
        ArrayList arrayList = new ArrayList();
        for (xc1$a xc1_a : xc1_aArr) {
            if (xc1_a == null || xc1_a.b.length <= 1) {
                arrayList.add(null);
            } else {
                p$a p_aBuilder = p.builder();
                p_aBuilder.j(new n3$a(0L, 0L));
                arrayList.add(p_aBuilder);
            }
        }
        long[][] jArrQ = q(xc1_aArr);
        int[] iArr = new int[jArrQ.length];
        long[] jArr = new long[jArrQ.length];
        for (int i = 0; i < jArrQ.length; i++) {
            long[] jArr2 = jArrQ[i];
            jArr[i] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        o(arrayList, jArr);
        p pVarR = r(jArrQ);
        for (int i2 = 0; i2 < pVarR.size(); i2++) {
            int iIntValue = ((Integer) pVarR.get(i2)).intValue();
            int i3 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i3;
            jArr[iIntValue] = jArrQ[iIntValue][i3];
            o(arrayList, jArr);
        }
        for (int i4 = 0; i4 < xc1_aArr.length; i4++) {
            if (arrayList.get(i4) != null) {
                jArr[i4] = jArr[i4] * 2;
            }
        }
        o(arrayList, jArr);
        p$a p_aBuilder2 = p.builder();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            p$a p_a = (p$a) arrayList.get(i5);
            p_aBuilder2.j(p_a == null ? p.of() : p_a.n());
        }
        return p_aBuilder2.n();
    }

    public static long[][] q(xc1$a[] xc1_aArr) {
        long[][] jArr = new long[xc1_aArr.length][];
        for (int i = 0; i < xc1_aArr.length; i++) {
            xc1$a xc1_a = xc1_aArr[i];
            if (xc1_a == null) {
                jArr[i] = new long[0];
            } else {
                jArr[i] = new long[xc1_a.b.length];
                int i2 = 0;
                while (true) {
                    int[] iArr = xc1_a.b;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    long j = xc1_a.a.a(iArr[i2]).j;
                    long[] jArr2 = jArr[i];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i2] = j;
                    i2++;
                }
                Arrays.sort(jArr[i]);
            }
        }
        return jArr;
    }

    public static p r(long[][] jArr) {
        vl2 vl2VarE = b0.c().a().e();
        for (int i = 0; i < jArr.length; i++) {
            long[] jArr2 = jArr[i];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i2 = 0;
                while (true) {
                    long[] jArr3 = jArr[i];
                    double dLog = 0.0d;
                    if (i2 >= jArr3.length) {
                        break;
                    }
                    long j = jArr3[i2];
                    if (j != -1) {
                        dLog = Math.log(j);
                    }
                    dArr[i2] = dLog;
                    i2++;
                }
                int i3 = length - 1;
                double d = dArr[i3] - dArr[0];
                int i4 = 0;
                while (i4 < i3) {
                    double d2 = dArr[i4];
                    i4++;
                    vl2VarE.put(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i4]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i));
                }
            }
        }
        return p.copyOf(vl2VarE.values());
    }

    @Override // defpackage.xc1
    public int f() {
        return this.t;
    }

    @Override // defpackage.io, defpackage.xc1
    public void g(float f) {
        this.s = f;
    }

    @Override // defpackage.io, defpackage.xc1
    public void j() {
        this.v = -9223372036854775807L;
    }

    @Override // defpackage.io, defpackage.xc1
    public void e() {
    }
}
