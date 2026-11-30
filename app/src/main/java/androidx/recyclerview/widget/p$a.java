package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p$a {
    public int a = 0;
    public int b;
    public int c;
    public int d;
    public int e;

    public void a(int i) {
        this.a = i | this.a;
    }

    public boolean b() {
        int i = this.a;
        if ((i & 7) != 0 && (i & c(this.d, this.b)) == 0) {
            return false;
        }
        int i2 = this.a;
        if ((i2 & 112) != 0 && (i2 & (c(this.d, this.c) << 4)) == 0) {
            return false;
        }
        int i3 = this.a;
        if ((i3 & 1792) != 0 && (i3 & (c(this.e, this.b) << 8)) == 0) {
            return false;
        }
        int i4 = this.a;
        return (i4 & 28672) == 0 || ((c(this.e, this.c) << 12) & i4) != 0;
    }

    public int c(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i == i2 ? 2 : 4;
    }

    public void d() {
        this.a = 0;
    }

    public void e(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }
}
