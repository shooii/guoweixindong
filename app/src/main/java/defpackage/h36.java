package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class h36 extends s36 implements Serializable {
    private final transient Map zza;
    private transient int zzb;

    public h36(Map map) {
        p06.c(map.isEmpty());
        this.zza = map;
    }

    public static /* bridge */ /* synthetic */ int zzg(h36 h36Var) {
        return h36Var.zzb;
    }

    public static /* bridge */ /* synthetic */ Map zzn(h36 h36Var) {
        return h36Var.zza;
    }

    public static /* bridge */ /* synthetic */ void zzq(h36 h36Var, int i) {
        h36Var.zzb = i;
    }

    public static /* bridge */ /* synthetic */ void zzr(h36 h36Var, Object obj) {
        Object objRemove;
        try {
            objRemove = h36Var.zza.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            h36Var.zzb -= size;
        }
    }

    public abstract Collection zza();

    public Collection zzb() {
        throw null;
    }

    public Collection zzc(Collection collection) {
        throw null;
    }

    public Collection zzd(Object obj, Collection collection) {
        throw null;
    }

    @Override // defpackage.w86
    public final int zzh() {
        return this.zzb;
    }

    @Override // defpackage.s36
    public final Collection zzi() {
        return new n36(this);
    }

    public final Collection zzj(Object obj) {
        Collection collectionZza = (Collection) this.zza.get(obj);
        if (collectionZza == null) {
            collectionZza = zza();
        }
        return zzd(obj, collectionZza);
    }

    public final Collection zzk(@CheckForNull Object obj) {
        Collection collection = (Collection) this.zza.remove(obj);
        if (collection == null) {
            return zzb();
        }
        Collection collectionZza = zza();
        collectionZza.addAll(collection);
        this.zzb -= collection.size();
        collection.clear();
        return zzc(collectionZza);
    }

    @Override // defpackage.s36
    public final Iterator zzl() {
        return new x16(this);
    }

    public final List zzm(Object obj, List list, @CheckForNull y26 y26Var) {
        return list instanceof RandomAccess ? new s26(this, obj, list, y26Var) : new e36(this, obj, list, y26Var);
    }

    @Override // defpackage.s36
    public final Map zzo() {
        return new g26(this, this.zza);
    }

    @Override // defpackage.s36
    public final Set zzp() {
        return new p26(this, this.zza);
    }

    @Override // defpackage.w86
    public final void zzs() {
        Iterator it = this.zza.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.zza.clear();
        this.zzb = 0;
    }

    @Override // defpackage.w86
    public final boolean zzt(Object obj, Object obj2) {
        Collection collection = (Collection) this.zza.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.zzb++;
            return true;
        }
        Collection collectionZza = zza();
        if (!collectionZza.add(obj2)) {
            nj5.a("New Collection violated the Collection spec");
            return false;
        }
        this.zzb++;
        this.zza.put(obj, collectionZza);
        return true;
    }
}
