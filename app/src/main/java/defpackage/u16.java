package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class u16 extends h36 implements o76 {
    public u16(Map map) {
        super(map);
    }

    @Override // defpackage.h36
    public /* bridge */ /* synthetic */ Collection zza() {
        throw null;
    }

    @Override // defpackage.h36
    public final /* synthetic */ Collection zzb() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.h36
    public final Collection zzc(Collection collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // defpackage.h36
    public final Collection zzd(Object obj, Collection collection) {
        return zzm(obj, (List) collection, null);
    }

    @Override // defpackage.o76
    public final List zze(Object obj) {
        return (List) super.zzj(obj);
    }

    public final List zzf(@CheckForNull Object obj) {
        return (List) super.zzk(obj);
    }
}
