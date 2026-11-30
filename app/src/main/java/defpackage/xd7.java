package defpackage;

import java.util.Iterator;
import java.util.Map$Entry;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class xd7 extends d87 {
    private final transient o67 zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    public xd7(o67 o67Var, Object[] objArr, int i, int i2) {
        this.zza = o67Var;
        this.zzb = objArr;
        this.zzc = i2;
    }

    public static /* synthetic */ int zzh(xd7 xd7Var) {
        return xd7Var.zzc;
    }

    public static /* synthetic */ Object[] zzi(xd7 xd7Var) {
        return xd7Var.zzb;
    }

    @Override // defpackage.jw6, java.util.AbstractCollection, java.util.Collection, java.util.Set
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

    @Override // defpackage.d87, defpackage.jw6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return zzf().zzk(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // defpackage.jw6
    public final int zza(Object[] objArr, int i) {
        return zzf().zza(objArr, 0);
    }

    @Override // defpackage.d87, defpackage.jw6
    public final lw5 zzd() {
        return zzf().zzk(0);
    }

    @Override // defpackage.d87
    public final u37 zzg() {
        return new pc7(this);
    }
}
