package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c60 {
    public int a = -1;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;
    public boolean e = true;
    public boolean f = false;
    public boolean g = false;
    public boolean h = false;
    public c60$a i = c60$a.AUTO;

    public c60$a a() {
        return this.i;
    }

    public int b() {
        return this.a;
    }

    public boolean c() {
        return this.e;
    }

    public boolean d() {
        return this.h;
    }

    public boolean e() {
        return this.c;
    }

    public boolean f() {
        return this.g;
    }

    public boolean g() {
        return this.d;
    }

    public boolean h() {
        return this.b;
    }

    public void i(boolean z) {
        this.e = z;
        if (z && this.f) {
            this.i = c60$a.CONTINUOUS;
        } else if (z) {
            this.i = c60$a.AUTO;
        } else {
            this.i = null;
        }
    }

    public void j(c60$a c60_a) {
        this.i = c60_a;
    }

    public void k(int i) {
        this.a = i;
    }
}
