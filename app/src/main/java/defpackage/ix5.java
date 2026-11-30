package defpackage;

import com.umeng.ccg.a;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ix5 extends nx5 {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ nx5 zzc;

    public ix5(nx5 nx5Var, int i, int i2) {
        this.zzc = nx5Var;
        this.zza = i;
        this.zzb = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        z97.a(i, this.zzb, a.H);
        return this.zzc.get(i + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // defpackage.nx5, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return zzf(i, i2);
    }

    @Override // defpackage.ow5
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // defpackage.ow5
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // defpackage.ow5
    @CheckForNull
    public final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // defpackage.nx5
    public final nx5 zzf(int i, int i2) {
        z97.c(i, i2, this.zzb);
        int i3 = this.zza;
        return this.zzc.zzf(i + i3, i2 + i3);
    }
}
