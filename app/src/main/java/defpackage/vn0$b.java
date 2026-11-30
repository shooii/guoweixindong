package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vn0$b implements hn0 {
    public final String a;
    public final vn0$a b;
    public Object c;

    public vn0$b(String str, vn0$a vn0_a) {
        this.a = str;
        this.b = vn0_a;
    }

    @Override // defpackage.hn0
    public Class a() {
        return this.b.a();
    }

    @Override // defpackage.hn0
    public void b() {
        try {
            this.b.close(this.c);
        } catch (IOException unused) {
        }
    }

    @Override // defpackage.hn0
    public void d(mx3 mx3Var, hn0$a hn0_a) {
        try {
            Object objB = this.b.b(this.a);
            this.c = objB;
            hn0_a.f(objB);
        } catch (IllegalArgumentException e) {
            hn0_a.c(e);
        }
    }

    @Override // defpackage.hn0
    public qn0 e() {
        return qn0.LOCAL;
    }

    @Override // defpackage.hn0
    public void cancel() {
    }
}
