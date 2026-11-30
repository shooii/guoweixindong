package defpackage;

import com.umeng.ccg.a;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class k27 extends u37 {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ u37 zzc;

    public k27(u37 u37Var, int i, int i2) {
        this.zzc = u37Var;
        this.zza = i;
        this.zzb = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gd6.a(i, this.zzb, a.H);
        return this.zzc.get(i + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // defpackage.u37, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return zzf(i, i2);
    }

    @Override // defpackage.jw6
    public final int zzb() {
        return this.zzc.zzc() + this.zza + this.zzb;
    }

    @Override // defpackage.jw6
    public final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // defpackage.jw6
    @CheckForNull
    public final Object[] zze() {
        return this.zzc.zze();
    }

    @Override // defpackage.u37
    public final u37 zzf(int i, int i2) {
        gd6.c(i, i2, this.zzb);
        u37 u37Var = this.zzc;
        int i3 = this.zza;
        return u37Var.zzf(i + i3, i2 + i3);
    }
}
