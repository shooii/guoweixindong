package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v92 implements fh1, mj2 {
    public static final v92 b = new v92(null);
    public final Object a;

    public v92(Object obj) {
        this.a = obj;
    }

    public static fh1 a(Object obj) {
        return new v92(bw3.c(obj, "instance cannot be null"));
    }

    @Override // defpackage.iz3
    public Object get() {
        return this.a;
    }
}
