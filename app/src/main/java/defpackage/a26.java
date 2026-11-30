package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a26 extends h86 {
    public final /* synthetic */ g26 a;

    public a26(g26 g26Var) {
        this.a = g26Var;
    }

    @Override // defpackage.h86
    public final Map a() {
        return this.a;
    }

    @Override // defpackage.h86, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Set setEntrySet = this.a.c.entrySet();
        setEntrySet.getClass();
        try {
            return setEntrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new d26(this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map$Entry map$Entry = (Map$Entry) obj;
        Objects.requireNonNull(map$Entry);
        g26 g26Var = this.a;
        h36.zzr(g26Var.d, map$Entry.getKey());
        return true;
    }
}
