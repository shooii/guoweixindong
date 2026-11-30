package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class d26 implements Iterator {
    public final Iterator a;
    public Collection b;
    public final /* synthetic */ g26 c;

    public d26(g26 g26Var) {
        this.c = g26Var;
        this.a = g26Var.c.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map$Entry map$Entry = (Map$Entry) this.a.next();
        this.b = (Collection) map$Entry.getValue();
        Object key = map$Entry.getKey();
        return new k66(key, this.c.d.zzd(key, (Collection) map$Entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        p06.e(this.b != null, "no calls to next() since the last call to remove()");
        this.a.remove();
        h36 h36Var = this.c.d;
        h36.zzq(h36Var, h36.zzg(h36Var) - this.b.size());
        this.b.clear();
        this.b = null;
    }
}
