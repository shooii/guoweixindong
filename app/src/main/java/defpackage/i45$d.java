package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i45$d {
    public final String a;
    public final int b;
    public final int c;
    public int d;
    public String e;

    public i45$d(int i, int i2, int i3) {
        String str;
        if (i != Integer.MIN_VALUE) {
            str = i + "/";
        } else {
            str = "";
        }
        this.a = str;
        this.b = i2;
        this.c = i3;
        this.d = Integer.MIN_VALUE;
        this.e = "";
    }

    public void a() {
        int i = this.d;
        this.d = i == Integer.MIN_VALUE ? this.b : i + this.c;
        this.e = this.a + this.d;
    }

    public String b() {
        d();
        return this.e;
    }

    public int c() {
        d();
        return this.d;
    }

    public final void d() {
        if (this.d != Integer.MIN_VALUE) {
            return;
        }
        uk5.a("generateNewId() must be called before retrieving ids.");
    }

    public i45$d(int i, int i2) {
        this(Integer.MIN_VALUE, i, i2);
    }
}
