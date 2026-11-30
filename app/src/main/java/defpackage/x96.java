package defpackage;

import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class x96 extends b76 {
    final transient Object[] zza;

    private x96(@CheckForNull Object obj, Object[] objArr, int i) {
        this.zza = objArr;
    }

    public static x96 zzg(int i, Object[] objArr, y66 y66Var) {
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[1];
        Objects.requireNonNull(obj2);
        b46.b(obj, obj2);
        return new x96(null, objArr, 1);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // defpackage.b76, java.util.Map
    @CheckForNull
    public final Object get(@CheckForNull Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            Object[] objArr = this.zza;
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            if (obj3.equals(obj)) {
                obj2 = objArr[1];
                Objects.requireNonNull(obj2);
            } else {
                obj2 = null;
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return 1;
    }

    @Override // defpackage.b76
    public final h66 zza() {
        return new u96(this.zza, 1, 1);
    }

    @Override // defpackage.b76
    public final f76 zzd() {
        return new o96(this, this.zza, 0, 1);
    }

    @Override // defpackage.b76
    public final f76 zze() {
        return new r96(this, new u96(this.zza, 0, 1));
    }
}
