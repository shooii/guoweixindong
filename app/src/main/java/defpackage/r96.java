package defpackage;

import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class r96 extends f76 {
    private final transient b76 zza;
    private final transient v66 zzb;

    public r96(b76 b76Var, v66 v66Var) {
        this.zza = b76Var;
        this.zzb = v66Var;
    }

    @Override // defpackage.h66, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // defpackage.f76, defpackage.h66, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.zzj(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // defpackage.h66
    public final int zza(Object[] objArr, int i) {
        return this.zzb.zza(objArr, i);
    }

    @Override // defpackage.f76, defpackage.h66
    public final la6 zzd() {
        return this.zzb.zzj(0);
    }
}
