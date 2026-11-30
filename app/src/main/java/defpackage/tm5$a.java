package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class tm5$a implements Comparator {
    public final /* synthetic */ tm5 a;

    public tm5$a(tm5 tm5Var) {
        this.a = tm5Var;
    }

    public static int a(ho5 ho5Var, ho5 ho5Var2) {
        return ho5Var2.c - ho5Var.c;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return a((ho5) obj, (ho5) obj2);
    }
}
