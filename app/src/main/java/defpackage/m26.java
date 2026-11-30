package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class m26 implements Iterator {
    public Map$Entry a;
    public final /* synthetic */ Iterator b;
    public final /* synthetic */ p26 c;

    public m26(p26 p26Var, Iterator it) {
        this.b = it;
        this.c = p26Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map$Entry map$Entry = (Map$Entry) this.b.next();
        this.a = map$Entry;
        return map$Entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        p06.e(this.a != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.a.getValue();
        this.b.remove();
        h36 h36Var = this.c.b;
        h36.zzq(h36Var, h36.zzg(h36Var) - collection.size());
        collection.clear();
        this.a = null;
    }
}
