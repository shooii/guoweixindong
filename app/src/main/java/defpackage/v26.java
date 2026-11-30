package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class v26 implements Iterator {
    public final Iterator a;
    public final Collection b;
    public final /* synthetic */ y26 c;

    public v26(y26 y26Var) {
        this.c = y26Var;
        Collection collection = y26Var.b;
        this.b = collection;
        this.a = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public final void a() {
        this.c.zzb();
        if (this.c.b == this.b) {
            return;
        }
        td.a();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        return this.a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
        h36 h36Var = this.c.e;
        h36.zzq(h36Var, h36.zzg(h36Var) - 1);
        this.c.c();
    }

    public v26(y26 y26Var, Iterator it) {
        this.c = y26Var;
        this.b = y26Var.b;
        this.a = it;
    }
}
