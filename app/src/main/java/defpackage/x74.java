package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class x74 {
    public static final Object a(Throwable th) {
        th.getClass();
        return new v74$b(th);
    }

    public static final void b(Object obj) throws Throwable {
        if (obj instanceof v74$b) {
            throw ((v74$b) obj).exception;
        }
    }
}
