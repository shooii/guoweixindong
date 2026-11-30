package defpackage;

import java.util.Iterator;
import java.util.Map$Entry;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class o96 extends f76 {
    private final transient b76 zza;
    private final transient Object[] zzb;
    private final transient int zzc = 1;

    public o96(b76 b76Var, Object[] objArr, int i, int i2) {
        this.zza = b76Var;
        this.zzb = objArr;
    }

    public static /* bridge */ /* synthetic */ int zzh(o96 o96Var) {
        return o96Var.zzc;
    }

    public static /* bridge */ /* synthetic */ Object[] zzi(o96 o96Var) {
        return o96Var.zzb;
    }

    @Override // defpackage.h66, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object obj) {
        if (obj instanceof Map$Entry) {
            Map$Entry map$Entry = (Map$Entry) obj;
            Object key = map$Entry.getKey();
            Object value = map$Entry.getValue();
            if (value != null && value.equals(this.zza.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.f76, defpackage.h66, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return zzf().zzj(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // defpackage.h66
    public final int zza(Object[] objArr, int i) {
        return zzf().zza(objArr, i);
    }

    @Override // defpackage.f76, defpackage.h66
    public final la6 zzd() {
        return zzf().zzj(0);
    }

    @Override // defpackage.f76
    public final v66 zzg() {
        return new l96(this);
    }
}
