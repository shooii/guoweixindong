package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cm2$c {
    public final Object a;
    public nq1$b b = new nq1$b();
    public boolean c;
    public boolean d;

    public cm2$c(Object obj) {
        this.a = obj;
    }

    public static /* synthetic */ void a(cm2$c cm2_c, cm2$b cm2_b) {
        cm2_c.d(cm2_b);
    }

    public void b(int i, cm2$a cm2_a) {
        if (this.d) {
            return;
        }
        if (i != -1) {
            this.b.a(i);
        }
        this.c = true;
        cm2_a.invoke(this.a);
    }

    public void c(cm2$b cm2_b) {
        if (this.d || !this.c) {
            return;
        }
        nq1 nq1VarE = this.b.e();
        this.b = new nq1$b();
        this.c = false;
        cm2_b.a(this.a, nq1VarE);
    }

    public final void d(cm2$b cm2_b) {
        this.d = true;
        if (cm2_b == null || !this.c) {
            return;
        }
        this.c = false;
        cm2_b.a(this.a, this.b.e());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cm2$c.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((cm2$c) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
