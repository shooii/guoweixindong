package defpackage;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class y0 extends d1 {
    public final boolean a(Map$Entry map$Entry) {
        map$Entry.getClass();
        return c(map$Entry);
    }

    public abstract boolean c(Map$Entry map$Entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map$Entry) {
            return a((Map$Entry) obj);
        }
        return false;
    }

    public abstract /* bridge */ boolean d(Map$Entry map$Entry);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Map$Entry) {
            return d((Map$Entry) obj);
        }
        return false;
    }
}
