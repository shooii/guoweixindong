package defpackage;

import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ai6 implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ mi6 d;

    public /* synthetic */ ai6(mi6 mi6Var, xh6 xh6Var) {
        this.d = mi6Var;
    }

    public final Iterator a() {
        Iterator it = this.c;
        if (it != null) {
            return it;
        }
        Iterator it2 = mi6.h(this.d).entrySet().iterator();
        this.c = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a + 1;
        mi6 mi6Var = this.d;
        if (i >= mi6.b(mi6Var)) {
            return !mi6.h(mi6Var).isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        mi6 mi6Var = this.d;
        return i < mi6.b(mi6Var) ? (uh6) mi6.k(mi6Var)[i] : (Map$Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            uk5.a("remove() was called before next()");
            return;
        }
        this.b = false;
        mi6.i(this.d);
        int i = this.a;
        mi6 mi6Var = this.d;
        if (i >= mi6.b(mi6Var)) {
            a().remove();
        } else {
            this.a = i - 1;
            mi6.e(mi6Var, i);
        }
    }
}
