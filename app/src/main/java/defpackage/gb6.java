package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gb6 implements re6 {
    public static final gb6 a = new gb6();

    public static gb6 c() {
        return a;
    }

    @Override // defpackage.re6
    public final oe6 a(Class cls) {
        if (!tb6.class.isAssignableFrom(cls)) {
            xm5.a("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (oe6) tb6.m(cls.asSubclass(tb6.class)).E(3, null, null);
        } catch (Exception e) {
            uy4.a("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }

    @Override // defpackage.re6
    public final boolean b(Class cls) {
        return tb6.class.isAssignableFrom(cls);
    }
}
