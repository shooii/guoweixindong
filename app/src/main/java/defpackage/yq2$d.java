package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class yq2$d {
    public final yq2 a;
    public int b;
    public int c;
    public int d;

    public yq2$d(yq2 yq2Var) {
        yq2Var.getClass();
        this.a = yq2Var;
        this.c = -1;
        this.d = yq2.access$getModCount$p(yq2Var);
        e();
    }

    public final void a() {
        if (yq2.access$getModCount$p(this.a) == this.d) {
            return;
        }
        td.a();
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final yq2 d() {
        return this.a;
    }

    public final void e() {
        while (this.b < yq2.access$getLength$p(this.a)) {
            int[] iArrAccess$getPresenceArray$p = yq2.access$getPresenceArray$p(this.a);
            int i = this.b;
            if (iArrAccess$getPresenceArray$p[i] >= 0) {
                return;
            } else {
                this.b = i + 1;
            }
        }
    }

    public final void f(int i) {
        this.b = i;
    }

    public final void g(int i) {
        this.c = i;
    }

    public final boolean hasNext() {
        return this.b < yq2.access$getLength$p(this.a);
    }

    public final void remove() {
        a();
        if (this.c == -1) {
            uk5.a("Call next() before removing element from the iterator.");
            return;
        }
        this.a.checkIsMutable$kotlin_stdlib();
        yq2.access$removeEntryAt(this.a, this.c);
        this.c = -1;
        this.d = yq2.access$getModCount$p(this.a);
    }
}
