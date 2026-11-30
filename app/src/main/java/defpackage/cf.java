package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cf implements qj4 {
    public final int a;
    public final long b;
    public final int c;

    public cf(int i, long j, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
    }

    public String toString() {
        return "AtomSizeTooSmall{type=" + f85.m1(this.a) + ", size=" + this.b + ", minHeaderSize=" + this.c + "}";
    }
}
