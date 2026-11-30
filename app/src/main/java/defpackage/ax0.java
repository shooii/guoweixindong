package defpackage;

import java.util.Collection;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ax0 implements iy$c {
    public final /* synthetic */ yl2 a;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Collection d;

    public /* synthetic */ ax0(yl2 yl2Var, Executor executor, boolean z, Collection collection) {
        this.a = yl2Var;
        this.b = executor;
        this.c = z;
        this.d = collection;
    }

    @Override // defpackage.iy$c
    public final Object a(iy$a iy_a) {
        return cx0.a(this.a, this.b, this.c, this.d, iy_a);
    }
}
