package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q23$a {
    public int a;
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public q23$a(q23$a q23_a) {
        this.a = q23_a.a;
        this.b = q23_a.b;
        this.c = q23_a.c;
        this.d = q23_a.d;
        this.e = q23_a.e;
        this.f = q23_a.f;
        this.g = q23_a.g;
    }

    public boolean a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (!q23.a(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return false;
        }
        this.a = i2;
        this.b = q23.b()[3 - i3];
        int i6 = q23.c()[i5];
        this.d = i6;
        if (i2 == 2) {
            this.d = i6 / 2;
        } else if (i2 == 0) {
            this.d = i6 / 4;
        }
        int i7 = (i >>> 9) & 1;
        this.g = q23.d(i2, i3);
        if (i3 == 3) {
            int i8 = i2 == 3 ? q23.e()[i4 - 1] : q23.f()[i4 - 1];
            this.f = i8;
            this.c = (((i8 * 12) / this.d) + i7) * 4;
        } else {
            if (i2 == 3) {
                int i9 = i3 == 2 ? q23.g()[i4 - 1] : q23.h()[i4 - 1];
                this.f = i9;
                this.c = ((i9 * 144) / this.d) + i7;
            } else {
                int i10 = q23.i()[i4 - 1];
                this.f = i10;
                this.c = (((i3 == 1 ? 72 : 144) * i10) / this.d) + i7;
            }
        }
        this.e = ((i >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }

    public q23$a() {
    }
}
