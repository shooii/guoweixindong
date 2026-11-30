package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gt3$e implements Runnable {
    public final float a;
    public final float b;
    public final long c = System.currentTimeMillis();
    public final float d;
    public final float e;
    public final /* synthetic */ gt3 f;

    public gt3$e(gt3 gt3Var, float f, float f2, float f3, float f4) {
        this.f = gt3Var;
        this.a = f3;
        this.b = f4;
        this.d = f;
        this.e = f2;
    }

    public final float a() {
        return gt3.p(this.f).getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.c) * 1.0f) / gt3.o(this.f)));
    }

    @Override // java.lang.Runnable
    public void run() {
        float fA = a();
        float f = this.d;
        gt3.n(this.f).b((f + ((this.e - f) * fA)) / this.f.K(), this.a, this.b);
        if (fA < 1.0f) {
            lg0.a(gt3.r(this.f), this);
        }
    }
}
