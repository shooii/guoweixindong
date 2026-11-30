package defpackage;

import com.umeng.ccg.a;
import java.util.AbstractMap$SimpleImmutableEntry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pc7 extends u37 {
    final /* synthetic */ xd7 zza;

    public pc7(xd7 xd7Var) {
        this.zza = xd7Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        gd6.a(i, xd7.zzh(this.zza), a.H);
        xd7 xd7Var = this.zza;
        int i2 = i + i;
        Object obj = xd7.zzi(xd7Var)[i2];
        obj.getClass();
        Object obj2 = xd7.zzi(xd7Var)[i2 + 1];
        obj2.getClass();
        return new AbstractMap$SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return xd7.zzh(this.zza);
    }
}
