package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yy3$b {
    public final int a;
    public final int b;
    public final float[] c;
    public final float[] d;

    public yy3$b(int i, float[] fArr, float[] fArr2, int i2) {
        this.a = i;
        fw3.d(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
        this.c = fArr;
        this.d = fArr2;
        this.b = i2;
    }

    public int a() {
        return this.c.length / 3;
    }
}
