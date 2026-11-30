package defpackage;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jz5 extends fy5 {
    private final transient zx5 zza;
    private final transient nx5 zzb;

    public jz5(zx5 zx5Var, nx5 nx5Var) {
        this.zza = zx5Var;
        this.zzb = nx5Var;
    }

    @Override // defpackage.ow5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // defpackage.fy5, defpackage.ow5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.zzj(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    @Override // defpackage.ow5
    public final int zza(Object[] objArr, int i) {
        return this.zzb.zza(objArr, 0);
    }

    @Override // defpackage.fy5, defpackage.ow5
    public final wz5 zzd() {
        return this.zzb.zzj(0);
    }
}
