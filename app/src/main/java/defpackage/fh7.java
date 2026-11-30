package defpackage;

import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class fh7 extends o67 {
    static final o67 zza = new fh7(null, new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    private fh7(@CheckForNull Object obj, Object[] objArr, int i) {
        this.zzb = objArr;
        this.zzc = i;
    }

    public static fh7 zzg(int i, Object[] objArr, e57 e57Var) {
        Object obj = objArr[0];
        obj.getClass();
        Object obj2 = objArr[1];
        obj2.getClass();
        in6.a(obj, obj2);
        return new fh7(null, objArr, 1);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    @Override // defpackage.o67, java.util.Map
    @CheckForNull
    public final Object get(@CheckForNull Object obj) {
        Object obj2;
        Object[] objArr = this.zzb;
        int i = this.zzc;
        if (obj != null && i == 1) {
            Object obj3 = objArr[0];
            obj3.getClass();
            if (obj3.equals(obj)) {
                obj2 = objArr[1];
                obj2.getClass();
            } else {
                obj2 = null;
            }
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzc;
    }

    @Override // defpackage.o67
    public final jw6 zza() {
        return new dg7(this.zzb, 1, this.zzc);
    }

    @Override // defpackage.o67
    public final d87 zzd() {
        return new xd7(this, this.zzb, 0, this.zzc);
    }

    @Override // defpackage.o67
    public final d87 zze() {
        return new ff7(this, new dg7(this.zzb, 0, this.zzc));
    }
}
