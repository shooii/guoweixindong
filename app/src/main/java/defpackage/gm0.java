package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gm0 {
    public int a = 0;
    public gm0$a b = gm0$a.NUMERIC;

    public int a() {
        return this.a;
    }

    public void b(int i) {
        this.a += i;
    }

    public boolean c() {
        return this.b == gm0$a.ALPHA;
    }

    public boolean d() {
        return this.b == gm0$a.ISO_IEC_646;
    }

    public void e() {
        this.b = gm0$a.ALPHA;
    }

    public void f() {
        this.b = gm0$a.ISO_IEC_646;
    }

    public void g() {
        this.b = gm0$a.NUMERIC;
    }

    public void h(int i) {
        this.a = i;
    }
}
