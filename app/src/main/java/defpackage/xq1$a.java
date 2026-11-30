package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xq1$a {
    public final List a;
    public final List b;
    public final List c;
    public long d;

    public xq1$a(xq1 xq1Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.c = arrayList3;
        this.d = 5000L;
        arrayList.addAll(xq1Var.c());
        arrayList2.addAll(xq1Var.b());
        arrayList3.addAll(xq1Var.d());
        this.d = xq1Var.a();
    }

    public xq1$a a(ly2 ly2Var, int i) {
        boolean z = false;
        hw3.b(ly2Var != null, "Point cannot be null.");
        if (i >= 1 && i <= 7) {
            z = true;
        }
        hw3.b(z, "Invalid metering mode " + i);
        if ((i & 1) != 0) {
            this.a.add(ly2Var);
        }
        if ((i & 2) != 0) {
            this.b.add(ly2Var);
        }
        if ((i & 4) != 0) {
            this.c.add(ly2Var);
        }
        return this;
    }

    public xq1 b() {
        return new xq1(this);
    }

    public xq1$a c(int i) {
        if ((i & 1) != 0) {
            this.a.clear();
        }
        if ((i & 2) != 0) {
            this.b.clear();
        }
        if ((i & 4) != 0) {
            this.c.clear();
        }
        return this;
    }

    public xq1$a(ly2 ly2Var, int i) {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = 5000L;
        a(ly2Var, i);
    }
}
