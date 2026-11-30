package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dr2$t extends dr2$c implements dr2$d0 {
    public volatile dr2$e0 c;

    public dr2$t(Object obj, int i) {
        super(obj, i);
        this.c = dr2.unsetWeakValueReference();
    }

    public static /* synthetic */ dr2$e0 d(dr2$t dr2_t) {
        return dr2_t.c;
    }

    public static /* synthetic */ dr2$e0 e(dr2$t dr2_t, dr2$e0 dr2_e0) {
        dr2_t.c = dr2_e0;
        return dr2_e0;
    }

    @Override // defpackage.dr2$d0
    public final dr2$e0 a() {
        return this.c;
    }

    @Override // defpackage.dr2$i
    public final Object getValue() {
        return this.c.get();
    }

    public /* synthetic */ dr2$t(Object obj, int i, dr2$a dr2_a) {
        this(obj, i);
    }
}
