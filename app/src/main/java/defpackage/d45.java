package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d45 {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public void a(g25 g25Var, g25$a g25_a) {
        if (this.c > 0) {
            g25Var.b(this.d, this.e, this.f, this.g, g25_a);
            this.c = 0;
        }
    }

    public void b() {
        this.b = false;
        this.c = 0;
    }

    public void c(g25 g25Var, long j, int i, int i2, int i3, g25$a g25_a) {
        fw3.t(this.g <= i2 + i3, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(g25Var, g25_a);
            }
        }
    }

    public void d(od1 od1Var) {
        if (this.b) {
            return;
        }
        od1Var.o(this.a, 0, 10);
        od1Var.g();
        if (r1.j(this.a) == 0) {
            return;
        }
        this.b = true;
    }
}
