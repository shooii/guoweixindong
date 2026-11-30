package androidx.recyclerview.widget;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$a implements Comparator {
    public int a(f$c f_c, f$c f_c2) {
        RecyclerView recyclerView = f_c.d;
        if ((recyclerView == null) != (f_c2.d == null)) {
            return recyclerView == null ? 1 : -1;
        }
        boolean z = f_c.a;
        if (z != f_c2.a) {
            return z ? -1 : 1;
        }
        int i = f_c2.b - f_c.b;
        if (i != 0) {
            return i;
        }
        int i2 = f_c.c - f_c2.c;
        if (i2 != 0) {
            return i2;
        }
        return 0;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((f$c) obj, (f$c) obj2);
    }
}
