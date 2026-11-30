package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a25 {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final zr1 g;
    public final int h;
    public final long[] i;
    public final long[] j;
    public final int k;
    public final b25[] l;

    public a25(int i, int i2, long j, long j2, long j3, long j4, zr1 zr1Var, int i3, b25[] b25VarArr, int i4, long[] jArr, long[] jArr2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = zr1Var;
        this.h = i3;
        this.l = b25VarArr;
        this.k = i4;
        this.i = jArr;
        this.j = jArr2;
    }

    public a25 a(zr1 zr1Var) {
        return new a25(this.a, this.b, this.c, this.d, this.e, this.f, zr1Var, this.h, this.l, this.k, this.i, this.j);
    }

    public b25 b(int i) {
        b25[] b25VarArr = this.l;
        if (b25VarArr == null) {
            return null;
        }
        return b25VarArr[i];
    }
}
