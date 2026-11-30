package defpackage;

import com.umeng.ccg.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class kb7 extends u37 {
    static final u37 zza = new kb7(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public kb7(Object[] objArr, int i) {
        this.zzb = objArr;
        this.zzc = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        gd6.a(i, this.zzc, a.H);
        Object obj = this.zzb[i];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // defpackage.u37, defpackage.jw6
    public final int zza(Object[] objArr, int i) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // defpackage.jw6
    public final int zzb() {
        return this.zzc;
    }

    @Override // defpackage.jw6
    public final int zzc() {
        return 0;
    }

    @Override // defpackage.jw6
    public final Object[] zze() {
        return this.zzb;
    }
}
