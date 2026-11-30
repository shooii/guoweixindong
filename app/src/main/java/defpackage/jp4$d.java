package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jp4$d {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public boolean f;
    public long g;
    public final /* synthetic */ jp4 h;

    public jp4$d(jp4 jp4Var, int i) {
        this.h = jp4Var;
        this.a = i;
    }

    public void a() {
        if (!jp4.c(this.h).isPlaying()) {
            if (this.f) {
                jp4.d(this.h).n(2);
            }
            this.f = false;
            return;
        }
        iz4 iz4VarS = jp4.c(this.h).s();
        Object objM = iz4VarS.q() ? null : iz4VarS.m(jp4.c(this.h).E());
        int iO = jp4.c(this.h).o();
        int I = jp4.c(this.h).I();
        long jV = jp4.c(this.h).V();
        if (objM != null && iO == -1) {
            jV -= iz4VarS.h(objM, jp4.e(this.h)).n();
        }
        long jD = jp4.f(this.h).d();
        if (this.f && Objects.equals(objM, this.b) && iO == this.c && I == this.d && jV == this.e) {
            if (jD - this.g >= this.a) {
                jp4.g(this.h).J(new kp4(2, this.a));
                return;
            }
            return;
        }
        this.f = true;
        this.g = jD;
        this.b = objM;
        this.c = iO;
        this.d = I;
        this.e = jV;
        jp4.d(this.h).n(2);
        jp4.d(this.h).a(2, this.a);
    }
}
