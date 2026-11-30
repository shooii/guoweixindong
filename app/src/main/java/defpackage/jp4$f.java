package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jp4$f {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ jp4 e;

    public jp4$f(jp4 jp4Var, int i) {
        this.e = jp4Var;
        this.a = i;
    }

    public void a() {
        int iR = jp4.c(this.e).r();
        if (!jp4.c(this.e).z() || jp4.c(this.e).getPlaybackState() == 1 || jp4.c(this.e).getPlaybackState() == 4 || iR == 0 || iR == 1) {
            if (this.c) {
                jp4.d(this.e).n(4);
            }
            this.c = false;
            return;
        }
        long jD = jp4.f(this.e).d();
        if (this.c && this.b == iR) {
            if (jD - this.d >= this.a) {
                jp4.g(this.e).J(new kp4(4, this.a));
            }
        } else {
            this.c = true;
            this.d = jD;
            this.b = iR;
            jp4.d(this.e).n(4);
            jp4.d(this.e).a(4, this.a);
        }
    }
}
