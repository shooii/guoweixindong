package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class yq2$b extends yq2$d implements Iterator, yh2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq2$b(yq2 yq2Var) {
        super(yq2Var);
        yq2Var.getClass();
    }

    public yq2$c h() {
        a();
        if (b() >= yq2.access$getLength$p(d())) {
            gv.a();
            return null;
        }
        int iB = b();
        f(iB + 1);
        g(iB);
        yq2$c yq2_c = new yq2$c(d(), c());
        e();
        return yq2_c;
    }

    public final void i(StringBuilder sb) {
        sb.getClass();
        if (b() >= yq2.access$getLength$p(d())) {
            gv.a();
            return;
        }
        int iB = b();
        f(iB + 1);
        g(iB);
        Object obj = yq2.access$getKeysArray$p(d())[c()];
        if (obj == d()) {
            sb.append("(this Map)");
        } else {
            sb.append(obj);
        }
        sb.append('=');
        Object[] objArrAccess$getValuesArray$p = yq2.access$getValuesArray$p(d());
        objArrAccess$getValuesArray$p.getClass();
        Object obj2 = objArrAccess$getValuesArray$p[c()];
        if (obj2 == d()) {
            sb.append("(this Map)");
        } else {
            sb.append(obj2);
        }
        e();
    }

    public final int j() {
        if (b() >= yq2.access$getLength$p(d())) {
            gv.a();
            return 0;
        }
        int iB = b();
        f(iB + 1);
        g(iB);
        Object obj = yq2.access$getKeysArray$p(d())[c()];
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object[] objArrAccess$getValuesArray$p = yq2.access$getValuesArray$p(d());
        objArrAccess$getValuesArray$p.getClass();
        Object obj2 = objArrAccess$getValuesArray$p[c()];
        int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        e();
        return iHashCode2;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return h();
    }
}
