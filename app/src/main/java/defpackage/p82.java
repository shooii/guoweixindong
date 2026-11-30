package defpackage;

import com.google.common.collect.x;
import java.util.Comparator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class p82 implements Comparator {
    public final /* synthetic */ Comparator a;

    public /* synthetic */ p82(Comparator comparator) {
        this.a = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return x.a(this.a, (Map$Entry) obj, (Map$Entry) obj2);
    }
}
