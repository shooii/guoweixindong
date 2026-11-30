package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ji$b implements gs4 {
    public final String a;
    public final ArrayList b = new ArrayList();
    public final ci c;

    public ji$b(String str, ci ciVar) {
        this.a = str;
        this.c = ciVar;
    }

    public static /* synthetic */ Object a(ji$b ji_b, dw1 dw1Var, cs4 cs4Var) {
        gs4 gs4VarF = cs4Var.F(ji_b.a);
        ji_b.b(gs4VarF);
        return dw1Var.apply(gs4VarF);
    }

    @Override // defpackage.gs4
    public long B() {
        return ((Long) e(new ki())).longValue();
    }

    @Override // defpackage.es4
    public void D(int i, String str) {
        i(i, str);
    }

    @Override // defpackage.es4
    public void H(int i, long j) {
        i(i, Long.valueOf(j));
    }

    @Override // defpackage.es4
    public void J(int i, byte[] bArr) {
        i(i, bArr);
    }

    @Override // defpackage.es4
    public void M(int i) {
        i(i, null);
    }

    public final void b(gs4 gs4Var) {
        int i = 0;
        while (i < this.b.size()) {
            int i2 = i + 1;
            Object obj = this.b.get(i);
            if (obj == null) {
                gs4Var.M(i2);
            } else if (obj instanceof Long) {
                gs4Var.H(i2, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                gs4Var.d(i2, ((Double) obj).doubleValue());
            } else if (obj instanceof String) {
                gs4Var.D(i2, (String) obj);
            } else if (obj instanceof byte[]) {
                gs4Var.J(i2, (byte[]) obj);
            }
            i = i2;
        }
    }

    @Override // defpackage.es4
    public void d(int i, double d) {
        i(i, Double.valueOf(d));
    }

    public final Object e(dw1 dw1Var) {
        return this.c.c(new mi(this, dw1Var));
    }

    public final void i(int i, Object obj) {
        int i2 = i - 1;
        if (i2 >= this.b.size()) {
            for (int size = this.b.size(); size <= i2; size++) {
                this.b.add(null);
            }
        }
        this.b.set(i2, obj);
    }

    @Override // defpackage.gs4
    public int u() {
        return ((Integer) e(new li())).intValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
