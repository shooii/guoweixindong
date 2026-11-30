package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class d60$b {
    public static d60$b a(int i) {
        return b(i, null);
    }

    public static d60$b b(int i, Throwable th) {
        return new bj(i, th);
    }

    public abstract Throwable c();

    public abstract int d();

    public d60$a e() {
        int iD = d();
        return (iD == 2 || iD == 1 || iD == 3) ? d60$a.RECOVERABLE : d60$a.CRITICAL;
    }
}
