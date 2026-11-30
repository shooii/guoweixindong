package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cn0 implements in0, hn0$a {
    public final List a;
    public final mo0 b;
    public final in0$a c;
    public int d;
    public fi2 e;
    public List f;
    public int g;
    public volatile h03$a h;
    public File i;

    public cn0(List list, mo0 mo0Var, in0$a in0_a) {
        this.d = -1;
        this.a = list;
        this.b = mo0Var;
        this.c = in0_a;
    }

    private boolean a() {
        return this.g < this.f.size();
    }

    @Override // defpackage.in0
    public boolean b() {
        cy1.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z = false;
                if (this.f != null && a()) {
                    this.h = null;
                    while (!z && a()) {
                        List list = this.f;
                        int i = this.g;
                        this.g = i + 1;
                        this.h = ((h03) list.get(i)).b(this.i, this.b.t(), this.b.f(), this.b.k());
                        if (this.h != null && this.b.u(this.h.c.a())) {
                            this.h.c.d(this.b.l(), this);
                            z = true;
                        }
                    }
                    cy1.e();
                    return z;
                }
                int i2 = this.d + 1;
                this.d = i2;
                if (i2 >= this.a.size()) {
                    cy1.e();
                    return false;
                }
                fi2 fi2Var = (fi2) this.a.get(this.d);
                File fileA = this.b.d().a(new dn0(fi2Var, this.b.p()));
                this.i = fileA;
                if (fileA != null) {
                    this.e = fi2Var;
                    this.f = this.b.j(fileA);
                    this.g = 0;
                }
            } catch (Throwable th) {
                cy1.e();
                throw th;
            }
        }
    }

    @Override // defpackage.hn0$a
    public void c(Exception exc) {
        this.c.a(this.e, exc, this.h.c, qn0.DATA_DISK_CACHE);
    }

    @Override // defpackage.in0
    public void cancel() {
        h03$a h03_a = this.h;
        if (h03_a != null) {
            h03_a.c.cancel();
        }
    }

    @Override // defpackage.hn0$a
    public void f(Object obj) {
        this.c.e(this.e, obj, this.h.c, qn0.DATA_DISK_CACHE, this.e);
    }

    public cn0(mo0 mo0Var, in0$a in0_a) {
        this(mo0Var.c(), mo0Var, in0_a);
    }
}
