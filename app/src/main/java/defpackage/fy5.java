package defpackage;

import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class fy5 extends ow5 implements Set {

    @CheckForNull
    private transient nx5 zza;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return sz5.a(this);
    }

    @Override // defpackage.ow5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // defpackage.ow5
    public abstract wz5 zzd();

    public final nx5 zzf() {
        nx5 nx5Var = this.zza;
        if (nx5Var != null) {
            return nx5Var;
        }
        nx5 nx5VarZzg = zzg();
        this.zza = nx5VarZzg;
        return nx5VarZzg;
    }

    public nx5 zzg() {
        Object[] array = toArray();
        int i = nx5.zzd;
        return nx5.zzg(array, array.length);
    }
}
