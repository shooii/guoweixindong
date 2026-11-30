package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qf0$a implements Comparator {
    public int a(qf0$b qf0_b, qf0$b qf0_b2) {
        return qf0_b2.g() - qf0_b.g();
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((qf0$b) obj, (qf0$b) obj2);
    }
}
