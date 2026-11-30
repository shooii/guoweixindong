package defpackage;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ff7 extends d87 {
    private final transient o67 zza;
    private final transient u37 zzb;

    public ff7(o67 o67Var, u37 u37Var) {
        this.zza = o67Var;
        this.zzb = u37Var;
    }

    @Override // defpackage.jw6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // defpackage.d87, defpackage.jw6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.zzk(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    @Override // defpackage.jw6
    public final int zza(Object[] objArr, int i) {
        return this.zzb.zza(objArr, 0);
    }

    @Override // defpackage.d87, defpackage.jw6
    public final lw5 zzd() {
        return this.zzb.zzk(0);
    }
}
