package defpackage;

import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class f76 extends h66 implements Set {

    @CheckForNull
    private transient v66 zza;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        return fa6.b(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return fa6.a(this);
    }

    @Override // defpackage.h66, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // defpackage.h66
    public abstract la6 zzd();

    public final v66 zzf() {
        v66 v66Var = this.zza;
        if (v66Var != null) {
            return v66Var;
        }
        v66 v66VarZzg = zzg();
        this.zza = v66VarZzg;
        return v66VarZzg;
    }

    public v66 zzg() {
        Object[] array = toArray();
        int i = v66.zzd;
        return v66.zzg(array, array.length);
    }
}
