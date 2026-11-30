package defpackage;

import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class dj2 implements Predicate {
    public final /* synthetic */ String a;

    public /* synthetic */ dj2(String str) {
        this.a = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ej2.a(this.a, (cj2) obj);
    }
}
