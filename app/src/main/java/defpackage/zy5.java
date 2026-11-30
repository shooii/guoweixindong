package defpackage;

import com.umeng.ccg.a;
import java.util.AbstractMap$SimpleImmutableEntry;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class zy5 extends nx5 {
    final /* synthetic */ ez5 zza;

    public zy5(ez5 ez5Var) {
        this.zza = ez5Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        z97.a(i, ez5.zzh(this.zza), a.H);
        int i2 = i + i;
        Object obj = ez5.zzi(this.zza)[i2];
        Objects.requireNonNull(obj);
        Object obj2 = ez5.zzi(this.zza)[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap$SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return ez5.zzh(this.zza);
    }
}
