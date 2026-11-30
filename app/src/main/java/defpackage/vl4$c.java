package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vl4$c {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final long e;
    public final List f;
    public final boolean g;
    public final long h;
    public final int i;
    public final int j;
    public final int k;

    public vl4$c(long j, boolean z, boolean z2, boolean z3, List list, long j2, boolean z4, long j3, int i, int i2, int i3) {
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = Collections.unmodifiableList(list);
        this.e = j2;
        this.g = z4;
        this.h = j3;
        this.i = i;
        this.j = i2;
        this.k = i3;
    }

    public static /* synthetic */ vl4$c a(op3 op3Var) {
        return b(op3Var);
    }

    public static vl4$c b(op3 op3Var) {
        ArrayList arrayList;
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        long j2;
        int i;
        int i2;
        int iQ;
        boolean z4;
        long jS;
        long jS2 = op3Var.S();
        boolean z5 = true;
        if ((op3Var.Q() & 128) == 0) {
            z5 = false;
        }
        ArrayList arrayList2 = new ArrayList();
        if (z5) {
            arrayList = arrayList2;
            z = false;
            z2 = false;
            j = -9223372036854775807L;
            z3 = false;
            j2 = -9223372036854775807L;
            i = 0;
            i2 = 0;
            iQ = 0;
        } else {
            int iQ2 = op3Var.Q();
            boolean z6 = (iQ2 & 128) != 0;
            boolean z7 = (iQ2 & 64) != 0 ? z5 : false;
            boolean z8 = (iQ2 & 32) != 0 ? z5 : false;
            long jS3 = z7 ? op3Var.S() : -9223372036854775807L;
            if (!z7) {
                int iQ3 = op3Var.Q();
                ArrayList arrayList3 = new ArrayList(iQ3);
                int i3 = 0;
                while (i3 < iQ3) {
                    arrayList3.add(new vl4$b(op3Var.Q(), op3Var.S(), null));
                    i3++;
                    iQ3 = iQ3;
                }
                arrayList2 = arrayList3;
            }
            if (z8) {
                long jQ = op3Var.Q();
                boolean z9 = (128 & jQ) != 0;
                jS = ((((jQ & 1) << 32) | op3Var.S()) * 1000) / 90;
                z4 = z9;
            } else {
                z4 = false;
                jS = -9223372036854775807L;
            }
            int iY = op3Var.Y();
            int iQ4 = op3Var.Q();
            boolean z10 = z6;
            z3 = z4;
            z = z10;
            iQ = op3Var.Q();
            long j3 = jS3;
            i = iY;
            i2 = iQ4;
            long j4 = jS;
            arrayList = arrayList2;
            z2 = z7;
            j = j3;
            j2 = j4;
        }
        return new vl4$c(jS2, z5, z, z2, arrayList, j, z3, j2, i, i2, iQ);
    }
}
