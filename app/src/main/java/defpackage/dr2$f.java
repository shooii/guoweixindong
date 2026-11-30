package defpackage;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$f extends dr2$h {
    public final /* synthetic */ dr2 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr2$f(dr2 dr2Var) {
        super(dr2Var);
        this.i = dr2Var;
    }

    public Map$Entry f() {
        return c();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return f();
    }
}
