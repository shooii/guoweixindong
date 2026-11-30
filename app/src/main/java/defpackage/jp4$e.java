package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jp4$e {
    public final int a;
    public Object b;
    public int c;
    public int d;
    public boolean e;
    public long f;
    public final /* synthetic */ jp4 g;

    public jp4$e(jp4 jp4Var, int i) {
        this.g = jp4Var;
        this.a = i;
    }

    public void a() {
        long duration;
        iz4 iz4VarS = jp4.c(this.g).s();
        Object objM = iz4VarS.q() ? null : iz4VarS.m(jp4.c(this.g).E());
        int iO = jp4.c(this.g).o();
        int I = jp4.c(this.g).I();
        long jV = jp4.c(this.g).V();
        if (objM == null || iO != -1) {
            duration = iO != -1 ? jp4.c(this.g).getDuration() : -9223372036854775807L;
        } else {
            iz4VarS.h(objM, jp4.e(this.g));
            jV -= jp4.e(this.g).n();
            duration = jp4.e(this.g).j();
        }
        boolean zIsPlaying = jp4.c(this.g).isPlaying();
        if (!zIsPlaying || duration == -9223372036854775807L || jV < duration) {
            jp4.d(this.g).n(3);
            if (zIsPlaying && duration != -9223372036854775807L) {
                jp4.d(this.g).a(3, (int) Math.ceil((duration - jV) / jp4.c(this.g).b().a));
            }
            this.e = false;
            return;
        }
        long jD = jp4.f(this.g).d();
        if (this.e && Objects.equals(objM, this.b) && iO == this.c && I == this.d) {
            if (jD - this.f >= this.a) {
                jp4.g(this.g).J(new kp4(3, this.a));
                return;
            }
            return;
        }
        this.e = true;
        this.f = jD;
        this.b = objM;
        this.c = iO;
        this.d = I;
        jp4.d(this.g).n(3);
        jp4.d(this.g).a(3, this.a);
    }
}
