package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nx3$a implements Comparator {
    public final /* synthetic */ nx3 a;

    public nx3$a(nx3 nx3Var) {
        this.a = nx3Var;
    }

    public int a(wj4 wj4Var, wj4 wj4Var2) {
        return wj4Var.c - wj4Var2.c;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((wj4) obj, (wj4) obj2);
    }
}
