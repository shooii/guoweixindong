package defpackage;

import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class d87 extends jw6 implements Set {

    @CheckForNull
    private transient u37 zza;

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
        return fw5.a(this);
    }

    @Override // defpackage.jw6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // defpackage.jw6
    public abstract lw5 zzd();

    public final u37 zzf() {
        u37 u37Var = this.zza;
        if (u37Var != null) {
            return u37Var;
        }
        u37 u37VarZzg = zzg();
        this.zza = u37VarZzg;
        return u37VarZzg;
    }

    public u37 zzg() {
        return u37.zzg(toArray());
    }
}
