package defpackage;

import com.umeng.ccg.a;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class i96 extends v66 {
    static final v66 zza = new i96(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public i96(Object[] objArr, int i) {
        this.zzb = objArr;
        this.zzc = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        p06.a(i, this.zzc, a.H);
        Object obj = this.zzb[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // defpackage.v66, defpackage.h66
    public final int zza(Object[] objArr, int i) {
        System.arraycopy(this.zzb, 0, objArr, i, this.zzc);
        return i + this.zzc;
    }

    @Override // defpackage.h66
    public final int zzb() {
        return this.zzc;
    }

    @Override // defpackage.h66
    public final int zzc() {
        return 0;
    }

    @Override // defpackage.h66
    public final Object[] zze() {
        return this.zzb;
    }
}
