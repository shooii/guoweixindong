package defpackage;

import com.google.common.collect.h;
import java.util.Comparator;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class me0 implements Supplier {
    public final /* synthetic */ Comparator a;

    public /* synthetic */ me0(Comparator comparator) {
        this.a = comparator;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return h.b(this.a);
    }
}
