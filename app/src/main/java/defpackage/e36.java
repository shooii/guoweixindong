package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class e36 extends y26 implements List {
    public final /* synthetic */ h36 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e36(h36 h36Var, Object obj, List list, y26 y26Var) {
        super(h36Var, obj, list, y26Var);
        this.f = h36Var;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        zzb();
        boolean zIsEmpty = this.b.isEmpty();
        ((List) this.b).add(i, obj);
        h36 h36Var = this.f;
        h36.zzq(h36Var, h36.zzg(h36Var) + 1);
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.b).addAll(i, collection);
        if (zAddAll) {
            int size2 = this.b.size();
            h36 h36Var = this.f;
            h36.zzq(h36Var, h36.zzg(h36Var) + (size2 - size));
            if (size == 0) {
                a();
                return true;
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzb();
        return ((List) this.b).get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        zzb();
        return ((List) this.b).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        zzb();
        return ((List) this.b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zzb();
        return new b36(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        zzb();
        Object objRemove = ((List) this.b).remove(i);
        h36 h36Var = this.f;
        h36.zzq(h36Var, h36.zzg(h36Var) - 1);
        c();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        zzb();
        return ((List) this.b).set(i, obj);
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        zzb();
        List listSubList = ((List) this.b).subList(i, i2);
        y26 y26Var = this.c;
        if (y26Var == null) {
            y26Var = this;
        }
        return this.f.zzm(this.a, listSubList, y26Var);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        zzb();
        return new b36(this, i);
    }
}
