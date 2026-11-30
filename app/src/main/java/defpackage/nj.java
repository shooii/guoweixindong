package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nj extends sy1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public nj(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    @Override // defpackage.sy1
    public String b() {
        return this.d;
    }

    @Override // defpackage.sy1
    public String c() {
        return this.b;
    }

    @Override // defpackage.sy1
    public String d() {
        return this.c;
    }

    @Override // defpackage.sy1
    public String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sy1) {
            sy1 sy1Var = (sy1) obj;
            if (this.a.equals(sy1Var.e()) && this.b.equals(sy1Var.c()) && this.c.equals(sy1Var.d()) && this.d.equals(sy1Var.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public String toString() {
        return "GraphicDeviceInfo{glVersion=" + this.a + ", eglVersion=" + this.b + ", glExtensions=" + this.c + ", eglExtensions=" + this.d + "}";
    }

    public /* synthetic */ nj(String str, String str2, String str3, String str4, nj$a nj_a) {
        this(str, str2, str3, str4);
    }
}
