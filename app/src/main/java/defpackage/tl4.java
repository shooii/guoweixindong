package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tl4 extends rl4 {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final List h;
    public final boolean i;
    public final long j;
    public final int k;
    public final int l;
    public final int m;

    public tl4(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List list, boolean z5, long j4, int i, int i2, int i3) {
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = j2;
        this.g = j3;
        this.h = Collections.unmodifiableList(list);
        this.i = z5;
        this.j = j4;
        this.k = i;
        this.l = i2;
        this.m = i3;
    }

    public static tl4 d(op3 op3Var, long j, pz4 pz4Var) {
        List list;
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int iQ;
        int iQ2;
        boolean z5;
        long jS = op3Var.S();
        boolean z6 = (op3Var.Q() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jS2 = -9223372036854775807L;
        if (z6) {
            list = list2;
            j2 = -9223372036854775807L;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            i = 0;
            iQ = 0;
            iQ2 = 0;
        } else {
            int iQ3 = op3Var.Q();
            boolean z7 = (iQ3 & 128) != 0;
            boolean z8 = (iQ3 & 64) != 0;
            boolean z9 = (iQ3 & 32) != 0;
            boolean z10 = (iQ3 & 16) != 0;
            long jE = (!z8 || z10) ? -9223372036854775807L : gz4.e(op3Var, j);
            if (!z8) {
                int iQ4 = op3Var.Q();
                ArrayList arrayList = new ArrayList(iQ4);
                int i2 = 0;
                while (i2 < iQ4) {
                    int iQ5 = op3Var.Q();
                    long jE2 = !z10 ? gz4.e(op3Var, j) : -9223372036854775807L;
                    arrayList.add(new tl4$b(iQ5, jE2, pz4Var.b(jE2), null));
                    i2++;
                    iQ4 = iQ4;
                }
                list2 = arrayList;
            }
            if (z9) {
                long jQ = op3Var.Q();
                boolean z11 = (128 & jQ) != 0;
                jS2 = ((((jQ & 1) << 32) | op3Var.S()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
            }
            int iY = op3Var.Y();
            long j3 = jE;
            j2 = jS2;
            jS2 = j3;
            iQ = op3Var.Q();
            iQ2 = op3Var.Q();
            i = iY;
            z4 = z5;
            z = z7;
            z2 = z8;
            list = list2;
            z3 = z10;
        }
        return new tl4(jS, z6, z, z2, z3, jS2, pz4Var.b(jS2), list, z4, j2, i, iQ, iQ2);
    }

    @Override // defpackage.rl4
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f + ", programSplicePlaybackPositionUs= " + this.g + " }";
    }
}
