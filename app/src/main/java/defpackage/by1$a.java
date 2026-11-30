package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class by1$a implements by1$b {
    public volatile Object a;
    public final /* synthetic */ by1$b b;

    public by1$a(by1$b by1_b) {
        this.b = by1_b;
    }

    @Override // defpackage.by1$b
    public Object get() {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        this.a = cw3.d(this.b.get());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.a;
    }
}
