package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dr2$r extends dr2$c implements dr2$i {
    public volatile Object c;

    public dr2$r(Object obj, int i) {
        super(obj, i);
        this.c = null;
    }

    public static /* synthetic */ Object d(dr2$r dr2_r) {
        return dr2_r.c;
    }

    public static /* synthetic */ Object e(dr2$r dr2_r, Object obj) {
        dr2_r.c = obj;
        return obj;
    }

    @Override // defpackage.dr2$i
    public final Object getValue() {
        return this.c;
    }

    public /* synthetic */ dr2$r(Object obj, int i, dr2$a dr2_a) {
        this(obj, i);
    }
}
