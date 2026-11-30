package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jp4$c {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public long e;
    public long f;
    public boolean g;
    public long h;
    public final /* synthetic */ jp4 i;

    public jp4$c(jp4 jp4Var, int i) {
        this.i = jp4Var;
        this.a = i;
    }

    public void a() {
        if (jp4.c(this.i).getPlaybackState() != 2 || !jp4.c(this.i).z() || jp4.c(this.i).r() != 0) {
            if (this.g) {
                jp4.d(this.i).n(1);
            }
            this.g = false;
            return;
        }
        iz4 iz4VarS = jp4.c(this.i).s();
        Object objM = iz4VarS.q() ? null : iz4VarS.m(jp4.c(this.i).E());
        int iO = jp4.c(this.i).o();
        int I = jp4.c(this.i).I();
        long jL = jp4.c(this.i).L();
        long jMax = Math.max(0L, jp4.c(this.i).d() - Math.max(0L, jL - jp4.c(this.i).V()));
        if (objM != null && iO == -1) {
            jL -= iz4VarS.h(objM, jp4.e(this.i)).n();
        }
        long jD = jp4.f(this.i).d();
        if (this.g && Objects.equals(objM, this.b) && iO == this.c && I == this.d && jL == this.e && jMax == this.f) {
            if (jD - this.h >= this.a) {
                jp4.g(this.i).J(new kp4(1, this.a));
                return;
            }
            return;
        }
        this.g = true;
        this.h = jD;
        this.b = objM;
        this.c = iO;
        this.d = I;
        this.e = jL;
        this.f = jMax;
        jp4.d(this.i).n(1);
        jp4.d(this.i).a(1, this.a);
    }
}
