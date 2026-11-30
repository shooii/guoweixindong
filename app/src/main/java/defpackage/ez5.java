package defpackage;

import java.util.Iterator;
import java.util.Map$Entry;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ez5 extends fy5 {
    private final transient zx5 zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    public ez5(zx5 zx5Var, Object[] objArr, int i, int i2) {
        this.zza = zx5Var;
        this.zzb = objArr;
        this.zzc = i2;
    }

    public static /* bridge */ /* synthetic */ int zzh(ez5 ez5Var) {
        return ez5Var.zzc;
    }

    public static /* bridge */ /* synthetic */ Object[] zzi(ez5 ez5Var) {
        return ez5Var.zzb;
    }

    @Override // defpackage.ow5, java.util.AbstractCollection, java.util.Collection, java.util.Set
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

    @Override // defpackage.fy5, defpackage.ow5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return zzf().zzj(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // defpackage.ow5
    public final int zza(Object[] objArr, int i) {
        return zzf().zza(objArr, 0);
    }

    @Override // defpackage.fy5, defpackage.ow5
    public final wz5 zzd() {
        return zzf().zzj(0);
    }

    @Override // defpackage.fy5
    public final nx5 zzg() {
        return new zy5(this);
    }
}
