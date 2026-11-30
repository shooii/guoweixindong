package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class yq2$f extends yq2$d implements Iterator, yh2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq2$f(yq2 yq2Var) {
        super(yq2Var);
        yq2Var.getClass();
    }

    @Override // java.util.Iterator
    public Object next() {
        a();
        if (b() >= yq2.access$getLength$p(d())) {
            gv.a();
            return null;
        }
        int iB = b();
        f(iB + 1);
        g(iB);
        Object[] objArrAccess$getValuesArray$p = yq2.access$getValuesArray$p(d());
        objArrAccess$getValuesArray$p.getClass();
        Object obj = objArrAccess$getValuesArray$p[c()];
        e();
        return obj;
    }
}
