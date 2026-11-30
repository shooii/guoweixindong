package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ta0 {
    public int[] a;
    public int b;
    public int c;
    public int d;

    public ta0(int i) {
        if (i < 1) {
            xm5.a("capacity must be >= 1");
            throw null;
        }
        if (i > 1073741824) {
            xm5.a("capacity must be <= 2^30");
            throw null;
        }
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        this.d = i - 1;
        this.a = new int[i];
    }

    public final void a(int i) {
        int[] iArr = this.a;
        int i2 = this.c;
        iArr[i2] = i;
        int i3 = this.d & (i2 + 1);
        this.c = i3;
        if (i3 == this.b) {
            c();
        }
    }

    public final void b() {
        this.c = this.b;
    }

    public final void c() {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = this.b;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 < 0) {
            tl5.a("Max array capacity exceeded");
            return;
        }
        int[] iArr2 = new int[i3];
        ae.e(iArr, iArr2, 0, i, length);
        ae.e(this.a, iArr2, i2, 0, this.b);
        this.a = iArr2;
        this.b = 0;
        this.c = length;
        this.d = i3 - 1;
    }

    public final boolean d() {
        return this.b == this.c;
    }

    public final int e() {
        int i = this.b;
        if (i == this.c) {
            ef0 ef0Var = ef0.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i2 = this.a[i];
        this.b = (i + 1) & this.d;
        return i2;
    }

    public ta0() {
        this(0, 1, null);
    }

    public /* synthetic */ ta0(int i, int i2, ts0 ts0Var) {
        this((i2 & 1) != 0 ? 8 : i);
    }
}
