package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zt0$b implements xd4 {
    public final /* synthetic */ zt0 a;

    public zt0$b(zt0 zt0Var) {
        this.a = zt0Var;
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        return new xd4$a(new zd4(j, f85.o((zt0.e(this.a) + BigInteger.valueOf(zt0.d(this.a).c(j)).multiply(BigInteger.valueOf(zt0.g(this.a) - zt0.e(this.a))).divide(BigInteger.valueOf(zt0.f(this.a))).longValue()) - 30000, zt0.e(this.a), zt0.g(this.a) - 1)));
    }

    @Override // defpackage.xd4
    public boolean e() {
        return true;
    }

    @Override // defpackage.xd4
    public long h() {
        return zt0.d(this.a).b(zt0.f(this.a));
    }

    public /* synthetic */ zt0$b(zt0 zt0Var, zt0$a zt0_a) {
        this(zt0Var);
    }
}
