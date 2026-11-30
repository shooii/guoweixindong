package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u92 implements eh1 {
    public static final u92 b = new u92(null);
    public final Object a;

    public u92(Object obj) {
        this.a = obj;
    }

    public static eh1 a(Object obj) {
        return new u92(dw3.c(obj, "instance cannot be null"));
    }

    @Override // defpackage.hz3
    public Object get() {
        return this.a;
    }
}
