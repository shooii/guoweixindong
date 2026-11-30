package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class im {
    public static im a() {
        return new wi(im$a.FATAL_ERROR, -1L);
    }

    public static im d(long j) {
        return new wi(im$a.OK, j);
    }

    public static im e() {
        return new wi(im$a.TRANSIENT_ERROR, -1L);
    }

    public abstract long b();

    public abstract im$a c();
}
