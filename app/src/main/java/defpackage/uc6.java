package defpackage;

import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class uc6 implements Iterator {
    public final Iterator a;

    public uc6(Iterator it) {
        this.a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map$Entry map$Entry = (Map$Entry) this.a.next();
        map$Entry.getValue();
        return map$Entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.a.remove();
    }
}
