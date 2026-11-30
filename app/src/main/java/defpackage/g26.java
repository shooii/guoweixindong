package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class g26 extends q86 {
    public final transient Map c;
    public final /* synthetic */ h36 d;

    public g26(h36 h36Var, Map map) {
        this.d = h36Var;
        this.c = map;
    }

    @Override // defpackage.q86
    public final Set a() {
        return new a26(this);
    }

    public final Collection b(Object obj) {
        Collection collection = (Collection) t86.a(this.c, obj);
        if (collection == null) {
            return null;
        }
        return this.d.zzd(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        h36 h36Var = this.d;
        if (this.c == h36.zzn(h36Var)) {
            h36Var.zzs();
        } else {
            l76.a(new d26(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return t86.b(this.c, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        return b(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.d.zzw();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.c.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection collectionZza = this.d.zza();
        collectionZza.addAll(collection);
        h36 h36Var = this.d;
        h36.zzq(h36Var, h36.zzg(h36Var) - collection.size());
        collection.clear();
        return collectionZza;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.c.toString();
    }
}
