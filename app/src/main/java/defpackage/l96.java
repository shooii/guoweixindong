package defpackage;

import com.umeng.ccg.a;
import java.util.AbstractMap$SimpleImmutableEntry;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class l96 extends v66 {
    final /* synthetic */ o96 zza;

    public l96(o96 o96Var) {
        this.zza = o96Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        p06.a(i, o96.zzh(this.zza), a.H);
        int i2 = i + i;
        Object obj = o96.zzi(this.zza)[i2];
        Objects.requireNonNull(obj);
        Object obj2 = o96.zzi(this.zza)[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap$SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return o96.zzh(this.zza);
    }
}
