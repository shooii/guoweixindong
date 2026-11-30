package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class dr2$c implements dr2$i {
    public final Object a;
    public final int b;

    public dr2$c(Object obj, int i) {
        this.a = obj;
        this.b = i;
    }

    @Override // defpackage.dr2$i
    public final int b() {
        return this.b;
    }

    @Override // defpackage.dr2$i
    public dr2$i c() {
        return null;
    }

    @Override // defpackage.dr2$i
    public final Object getKey() {
        return this.a;
    }
}
