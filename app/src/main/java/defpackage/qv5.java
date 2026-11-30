package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class qv5 implements Callable {
    public final /* synthetic */ d03 a;
    public final /* synthetic */ p92 b;

    public /* synthetic */ qv5(d03 d03Var, p92 p92Var) {
        this.a = d03Var;
        this.b = p92Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.a.i(this.b);
    }
}
