package defpackage;

import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p90$c extends Property {
    public p90$c(Class cls, String str) {
        super(cls, str);
    }

    public PointF a(p90$k p90_k) {
        return null;
    }

    public void b(p90$k p90_k, PointF pointF) {
        p90_k.c(pointF);
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return a((p90$k) obj);
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        b((p90$k) obj, (PointF) obj2);
    }
}
